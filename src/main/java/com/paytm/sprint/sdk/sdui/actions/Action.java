package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.Q5YIo;
import Cb.QChIE25g;
import Cb.RNKsLmd;
import Cb.YcaGN;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:#\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u0082\u0001\"<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]¨\u0006^"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "<init>", "()V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;LBb/LNd998w;LAb/XbU7b;)V", "", "fromCaller", "Z", "getFromCaller", "()Z", "setFromCaller", "(Z)V", "getFromCaller$annotations", "Companion", "OpenSprintUI", "OpenSprintDeeplink", "OpenSprintDialog", "OpenSprintBottomSheet", "SetState", "RequestFocus", "TriggerOnChange", "ScrollTo", "ResetForm", "SubmitDialog", "SubmitForm", "HttpRequest", "ShowToast", "ShowDialog", "ValidateForm", "Validate", ThreatDetectionStatus.VULN_ACTION_LOG, "Delay", "Vibrate", "CopyToClipboard", "DispatchEvent", "Emit", "Deeplink", "GoBack", "FinishHost", "Sequence", "Parallel", "Condition", "Debounce", "Loop", "Switch", "TriggerAnimation", "TriggerRiveInput", "CustomSprintAction", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Action {
    private boolean fromCaller;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Action._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return (p739yb.AAnYcst) Action.$cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0018R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010*\u001a\u0004\b/\u0010\u001c¨\u00063"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "", "ms", "", "condition", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;JLjava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILcom/paytm/sprint/sdk/sdui/actions/Action;JLjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Lcom/paytm/sprint/sdk/sdui/actions/Action;", "component2", "()J", "component3", "()Ljava/lang/String;", "copy", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;JLjava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "getAction", "getAction$annotations", "()V", "J", "getMs", "getMs$annotations", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Debounce extends Action {
        private final Action action;
        private final String condition;
        private final long ms;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final p739yb.AAnYcst[] $childSerializers = {Action.INSTANCE.serializer(), null, null};

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Debounce$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Debounce(int i10, Action action, long j10, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Debounce$$serializer.INSTANCE.getDescriptor());
            }
            this.action = action;
            if ((i10 & 2) == 0) {
                this.ms = 300L;
            } else {
                this.ms = j10;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        public static /* synthetic */ Debounce copy$default(Debounce debounce, Action action, long j10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                action = debounce.action;
            }
            if ((i10 & 2) != 0) {
                j10 = debounce.ms;
            }
            if ((i10 & 4) != 0) {
                str = debounce.condition;
            }
            return debounce.copy(action, j10, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Debounce self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.wtGiK9b(serialDesc, 0, $childSerializers[0], self.action);
            if (output.rtsRj(serialDesc, 1) || self.ms != 300) {
                output.jdF33N(serialDesc, 1, self.ms);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getMs() {
            return this.ms;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Debounce copy(Action action, long ms2, String condition) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Debounce(action, ms2, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Debounce)) {
                return false;
            }
            Debounce debounce = (Debounce) other;
            return Intrinsics.areEqual(this.action, debounce.action) && this.ms == debounce.ms && Intrinsics.areEqual(this.condition, debounce.condition);
        }

        public final Action getAction() {
            return this.action;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final long getMs() {
            return this.ms;
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + Long.hashCode(this.ms)) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Debounce(action=" + this.action + ", ms=" + this.ms + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Debounce(Action action, long j10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(action, (i10 & 2) != 0 ? 300L : j10, (i10 & 4) != 0 ? null : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Debounce(Action action, long j10, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.ms = j10;
            this.condition = str;
        }

        public static /* synthetic */ void getAction$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getMs$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "url", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "()V", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Deeplink extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String url;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Deeplink$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Deeplink(int i10, String str, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Deeplink$$serializer.INSTANCE.getDescriptor());
            }
            this.url = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = deeplink.url;
            }
            if ((i10 & 2) != 0) {
                str2 = deeplink.condition;
            }
            return deeplink.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Deeplink self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.url);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Deeplink copy(String url, String condition) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Deeplink(url, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Deeplink)) {
                return false;
            }
            Deeplink deeplink = (Deeplink) other;
            return Intrinsics.areEqual(this.url, deeplink.url) && Intrinsics.areEqual(this.condition, deeplink.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Deeplink(url=" + this.url + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Deeplink(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Deeplink(String url, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getUrl$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "ms", "", "condition", "<init>", "(JLjava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IJLjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()J", "component2", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getMs", "getMs$annotations", "()V", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Delay extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final long ms;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Delay$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Delay(int i10, long j10, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Delay$$serializer.INSTANCE.getDescriptor());
            }
            this.ms = j10;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        public static /* synthetic */ Delay copy$default(Delay delay, long j10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = delay.ms;
            }
            if ((i10 & 2) != 0) {
                str = delay.condition;
            }
            return delay.copy(j10, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Delay self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.jdF33N(serialDesc, 0, self.ms);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getMs() {
            return this.ms;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Delay copy(long ms2, String condition) {
            return new Delay(ms2, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Delay)) {
                return false;
            }
            Delay delay = (Delay) other;
            return this.ms == delay.ms && Intrinsics.areEqual(this.condition, delay.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final long getMs() {
            return this.ms;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.ms) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Delay(ms=" + this.ms + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Delay(long j10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, (i10 & 2) != 0 ? null : str);
        }

        public Delay(long j10, String str) {
            super(null);
            this.ms = j10;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getMs$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0015¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "condition", "<init>", "(Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "()V", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FinishHost extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$FinishHost$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public FinishHost() {
            this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public static /* synthetic */ FinishHost copy$default(FinishHost finishHost, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = finishHost.condition;
            }
            return finishHost.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(FinishHost self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            if (!output.rtsRj(serialDesc, 0) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final FinishHost copy(String condition) {
            return new FinishHost(condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishHost) && Intrinsics.areEqual(this.condition, ((FinishHost) other).condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public int hashCode() {
            String str = this.condition;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "FinishHost(condition=" + this.condition + ")";
        }

        public /* synthetic */ FinishHost(int i10, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if ((i10 & 1) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        public /* synthetic */ FinishHost(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }

        public FinishHost(String str) {
            super(null);
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\bB/\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0018R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u001a¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "condition", "Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "options", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;)V", "(Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "copy", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;)Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "()V", "Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "getOptions", "getOptions$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GoBack extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final ActionOptions options;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$GoBack$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public GoBack() {
            this((String) null, (ActionOptions) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public static /* synthetic */ GoBack copy$default(GoBack goBack, String str, ActionOptions actionOptions, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = goBack.condition;
            }
            if ((i10 & 2) != 0) {
                actionOptions = goBack.options;
            }
            return goBack.copy(str, actionOptions);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(GoBack self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            if (output.rtsRj(serialDesc, 0) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.condition);
            }
            if (!output.rtsRj(serialDesc, 1)) {
                if (Intrinsics.areEqual(self.options, new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null))) {
                    return;
                }
            }
            output.wtGiK9b(serialDesc, 1, ActionOptions$$serializer.INSTANCE, self.options);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ActionOptions getOptions() {
            return this.options;
        }

        public final GoBack copy(String condition, ActionOptions options) {
            Intrinsics.checkNotNullParameter(options, "options");
            return new GoBack(condition, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoBack)) {
                return false;
            }
            GoBack goBack = (GoBack) other;
            return Intrinsics.areEqual(this.condition, goBack.condition) && Intrinsics.areEqual(this.options, goBack.options);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final ActionOptions getOptions() {
            return this.options;
        }

        public int hashCode() {
            String str = this.condition;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.options.hashCode();
        }

        public String toString() {
            return "GoBack(condition=" + this.condition + ", options=" + this.options + ")";
        }

        public /* synthetic */ GoBack(int i10, String str, ActionOptions actionOptions, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            this.condition = (i10 & 1) == 0 ? null : str;
            if ((i10 & 2) == 0) {
                this.options = new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null);
            } else {
                this.options = actionOptions;
            }
        }

        public /* synthetic */ GoBack(String str, ActionOptions actionOptions, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null) : actionOptions);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoBack(String str, ActionOptions options) {
            super(null);
            Intrinsics.checkNotNullParameter(options, "options");
            this.condition = str;
            this.options = options;
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Use GoBack(condition, options).", replaceWith = @ReplaceWith(expression = "GoBack(condition, ActionOptions())", imports = {}))
        public GoBack(String str) {
            this(str, new ActionOptions(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null));
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getOptions$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B-\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ:\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b#\u0010\u001bJ\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u0019R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010-\u0012\u0004\b/\u0010,\u001a\u0004\b.\u0010\u001bR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00100\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u001dR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00103\u0012\u0004\b5\u0010,\u001a\u0004\b4\u0010\u001f¨\u00068"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "", "count", "", "delayMs", "", "condition", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;IJLjava/lang/String;)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILcom/paytm/sprint/sdk/sdui/actions/Action;IJLjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Lcom/paytm/sprint/sdk/sdui/actions/Action;", "component2", "()I", "component3", "()J", "component4", "()Ljava/lang/String;", "copy", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;IJLjava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "getAction", "getAction$annotations", "()V", "I", "getCount", "getCount$annotations", "J", "getDelayMs", "getDelayMs$annotations", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Loop extends Action {
        private final Action action;
        private final String condition;
        private final int count;
        private final long delayMs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final p739yb.AAnYcst[] $childSerializers = {Action.INSTANCE.serializer(), null, null, null};

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Loop$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Loop(int i10, Action action, int i11, long j10, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$Loop$$serializer.INSTANCE.getDescriptor());
            }
            this.action = action;
            this.count = i11;
            if ((i10 & 4) == 0) {
                this.delayMs = 0L;
            } else {
                this.delayMs = j10;
            }
            if ((i10 & 8) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        public static /* synthetic */ Loop copy$default(Loop loop, Action action, int i10, long j10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                action = loop.action;
            }
            if ((i11 & 2) != 0) {
                i10 = loop.count;
            }
            if ((i11 & 4) != 0) {
                j10 = loop.delayMs;
            }
            if ((i11 & 8) != 0) {
                str = loop.condition;
            }
            String str2 = str;
            return loop.copy(action, i10, j10, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Loop self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.wtGiK9b(serialDesc, 0, $childSerializers[0], self.action);
            output.eTQUrp(serialDesc, 1, self.count);
            if (output.rtsRj(serialDesc, 2) || self.delayMs != 0) {
                output.jdF33N(serialDesc, 2, self.delayMs);
            }
            if (!output.rtsRj(serialDesc, 3) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Loop copy(Action action, int count, long delayMs, String condition) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Loop(action, count, delayMs, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loop)) {
                return false;
            }
            Loop loop = (Loop) other;
            return Intrinsics.areEqual(this.action, loop.action) && this.count == loop.count && this.delayMs == loop.delayMs && Intrinsics.areEqual(this.condition, loop.condition);
        }

        public final Action getAction() {
            return this.action;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }

        public int hashCode() {
            int iHashCode = ((((this.action.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.delayMs)) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Loop(action=" + this.action + ", count=" + this.count + ", delayMs=" + this.delayMs + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Loop(Action action, int i10, long j10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(action, i10, (i11 & 4) != 0 ? 0L : j10, (i11 & 8) != 0 ? null : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loop(Action action, int i10, long j10, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.count = i10;
            this.delayMs = j10;
            this.condition = str;
        }

        public static /* synthetic */ void getAction$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getCount$annotations() {
        }

        public static /* synthetic */ void getDelayMs$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "actions", "", "condition", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getActions", "getActions$annotations", "()V", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parallel extends Action {
        private final List<Action> actions;
        private final String condition;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final p739yb.AAnYcst[] $childSerializers = {new Cb.N1vNRFSd(Action.INSTANCE.serializer()), null};

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Parallel$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Parallel(int i10, List list, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Parallel$$serializer.INSTANCE.getDescriptor());
            }
            this.actions = list;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parallel copy$default(Parallel parallel, List list, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = parallel.actions;
            }
            if ((i10 & 2) != 0) {
                str = parallel.condition;
            }
            return parallel.copy(list, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Parallel self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.wtGiK9b(serialDesc, 0, $childSerializers[0], self.actions);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        public final List<Action> component1() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Parallel copy(List<? extends Action> actions, String condition) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            return new Parallel(actions, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parallel)) {
                return false;
            }
            Parallel parallel = (Parallel) other;
            return Intrinsics.areEqual(this.actions, parallel.actions) && Intrinsics.areEqual(this.condition, parallel.condition);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final String getCondition() {
            return this.condition;
        }

        public int hashCode() {
            int iHashCode = this.actions.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Parallel(actions=" + this.actions + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Parallel(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i10 & 2) != 0 ? null : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Parallel(List<? extends Action> actions, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions = actions;
            this.condition = str;
        }

        public static /* synthetic */ void getActions$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "componentId", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getComponentId", "getComponentId$annotations", "()V", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RequestFocus extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String componentId;
        private final String condition;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$RequestFocus$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ RequestFocus(int i10, String str, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$RequestFocus$$serializer.INSTANCE.getDescriptor());
            }
            this.componentId = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public static /* synthetic */ RequestFocus copy$default(RequestFocus requestFocus, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = requestFocus.componentId;
            }
            if ((i10 & 2) != 0) {
                str2 = requestFocus.condition;
            }
            return requestFocus.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(RequestFocus self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.componentId);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getComponentId() {
            return this.componentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final RequestFocus copy(String componentId, String condition) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            return new RequestFocus(componentId, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestFocus)) {
                return false;
            }
            RequestFocus requestFocus = (RequestFocus) other;
            return Intrinsics.areEqual(this.componentId, requestFocus.componentId) && Intrinsics.areEqual(this.condition, requestFocus.condition);
        }

        public final String getComponentId() {
            return this.componentId;
        }

        public final String getCondition() {
            return this.condition;
        }

        public int hashCode() {
            int iHashCode = this.componentId.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RequestFocus(componentId=" + this.componentId + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ RequestFocus(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestFocus(String componentId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            this.componentId = componentId;
            this.condition = str;
        }

        public static /* synthetic */ void getComponentId$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "formId", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFormId", "getFormId$annotations", "()V", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ResetForm extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String formId;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$ResetForm$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ResetForm(int i10, String str, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$ResetForm$$serializer.INSTANCE.getDescriptor());
            }
            this.formId = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public static /* synthetic */ ResetForm copy$default(ResetForm resetForm, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = resetForm.formId;
            }
            if ((i10 & 2) != 0) {
                str2 = resetForm.condition;
            }
            return resetForm.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ResetForm self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.formId);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormId() {
            return this.formId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final ResetForm copy(String formId, String condition) {
            Intrinsics.checkNotNullParameter(formId, "formId");
            return new ResetForm(formId, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResetForm)) {
                return false;
            }
            ResetForm resetForm = (ResetForm) other;
            return Intrinsics.areEqual(this.formId, resetForm.formId) && Intrinsics.areEqual(this.condition, resetForm.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getFormId() {
            return this.formId;
        }

        public int hashCode() {
            int iHashCode = this.formId.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ResetForm(formId=" + this.formId + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ ResetForm(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResetForm(String formId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(formId, "formId");
            this.formId = formId;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getFormId$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002HGBa\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fBi\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJl\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00102\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010\u001eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00102\u0012\u0004\b7\u00105\u001a\u0004\b6\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00108\u0012\u0004\b:\u00105\u001a\u0004\b9\u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010;\u0012\u0004\b=\u00105\u001a\u0004\b<\u0010#R\"\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010;\u0012\u0004\b?\u00105\u001a\u0004\b>\u0010#R\"\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010;\u0012\u0004\bA\u00105\u001a\u0004\b@\u0010#R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010B\u0012\u0004\bD\u00105\u001a\u0004\bC\u0010'R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u00102\u0012\u0004\bF\u00105\u001a\u0004\bE\u0010\u001e¨\u0006I"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "target", "direction", "", "index", "", "offset", "dx", "dy", "", "animate", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/String;)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/Float;", "component5", "component6", "component7", "()Z", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTarget", "getTarget$annotations", "()V", "getDirection", "getDirection$annotations", "Ljava/lang/Integer;", "getIndex", "getIndex$annotations", "Ljava/lang/Float;", "getOffset", "getOffset$annotations", "getDx", "getDx$annotations", "getDy", "getDy$annotations", "Z", "getAnimate", "getAnimate$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ScrollTo extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean animate;
        private final String condition;
        private final String direction;
        private final Float dx;
        private final Float dy;
        private final Integer index;
        private final Float offset;
        private final String target;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$ScrollTo$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ScrollTo(int i10, String str, String str2, Integer num, Float f10, Float f11, Float f12, boolean z10, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$ScrollTo$$serializer.INSTANCE.getDescriptor());
            }
            this.target = str;
            if ((i10 & 2) == 0) {
                this.direction = null;
            } else {
                this.direction = str2;
            }
            if ((i10 & 4) == 0) {
                this.index = null;
            } else {
                this.index = num;
            }
            if ((i10 & 8) == 0) {
                this.offset = null;
            } else {
                this.offset = f10;
            }
            if ((i10 & 16) == 0) {
                this.dx = null;
            } else {
                this.dx = f11;
            }
            if ((i10 & 32) == 0) {
                this.dy = null;
            } else {
                this.dy = f12;
            }
            if ((i10 & 64) == 0) {
                this.animate = true;
            } else {
                this.animate = z10;
            }
            if ((i10 & 128) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ ScrollTo copy$default(ScrollTo scrollTo, String str, String str2, Integer num, Float f10, Float f11, Float f12, boolean z10, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = scrollTo.target;
            }
            if ((i10 & 2) != 0) {
                str2 = scrollTo.direction;
            }
            if ((i10 & 4) != 0) {
                num = scrollTo.index;
            }
            if ((i10 & 8) != 0) {
                f10 = scrollTo.offset;
            }
            if ((i10 & 16) != 0) {
                f11 = scrollTo.dx;
            }
            if ((i10 & 32) != 0) {
                f12 = scrollTo.dy;
            }
            if ((i10 & 64) != 0) {
                z10 = scrollTo.animate;
            }
            if ((i10 & 128) != 0) {
                str3 = scrollTo.condition;
            }
            boolean z11 = z10;
            String str4 = str3;
            Float f13 = f11;
            Float f14 = f12;
            return scrollTo.copy(str, str2, num, f10, f13, f14, z11, str4);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ScrollTo self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.target);
            if (output.rtsRj(serialDesc, 1) || self.direction != null) {
                output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.direction);
            }
            if (output.rtsRj(serialDesc, 2) || self.index != null) {
                output.uTIfLNK0(serialDesc, 2, RNKsLmd.eszJ2B0a, self.index);
            }
            if (output.rtsRj(serialDesc, 3) || self.offset != null) {
                output.uTIfLNK0(serialDesc, 3, Cb.ItX6BnZf.eszJ2B0a, self.offset);
            }
            if (output.rtsRj(serialDesc, 4) || self.dx != null) {
                output.uTIfLNK0(serialDesc, 4, Cb.ItX6BnZf.eszJ2B0a, self.dx);
            }
            if (output.rtsRj(serialDesc, 5) || self.dy != null) {
                output.uTIfLNK0(serialDesc, 5, Cb.ItX6BnZf.eszJ2B0a, self.dy);
            }
            if (output.rtsRj(serialDesc, 6) || !self.animate) {
                output.nyeBEo(serialDesc, 6, self.animate);
            }
            if (!output.rtsRj(serialDesc, 7) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 7, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Float getDx() {
            return this.dx;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Float getDy() {
            return this.dy;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAnimate() {
            return this.animate;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final ScrollTo copy(String target, String direction, Integer index, Float offset, Float dx, Float dy, boolean animate, String condition) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new ScrollTo(target, direction, index, offset, dx, dy, animate, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScrollTo)) {
                return false;
            }
            ScrollTo scrollTo = (ScrollTo) other;
            return Intrinsics.areEqual(this.target, scrollTo.target) && Intrinsics.areEqual(this.direction, scrollTo.direction) && Intrinsics.areEqual(this.index, scrollTo.index) && Intrinsics.areEqual((Object) this.offset, (Object) scrollTo.offset) && Intrinsics.areEqual((Object) this.dx, (Object) scrollTo.dx) && Intrinsics.areEqual((Object) this.dy, (Object) scrollTo.dy) && this.animate == scrollTo.animate && Intrinsics.areEqual(this.condition, scrollTo.condition);
        }

        public final boolean getAnimate() {
            return this.animate;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDirection() {
            return this.direction;
        }

        public final Float getDx() {
            return this.dx;
        }

        public final Float getDy() {
            return this.dy;
        }

        public final Integer getIndex() {
            return this.index;
        }

        public final Float getOffset() {
            return this.offset;
        }

        public final String getTarget() {
            return this.target;
        }

        public int hashCode() {
            int iHashCode = this.target.hashCode() * 31;
            String str = this.direction;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.index;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Float f10 = this.offset;
            int iHashCode4 = (iHashCode3 + (f10 == null ? 0 : f10.hashCode())) * 31;
            Float f11 = this.dx;
            int iHashCode5 = (iHashCode4 + (f11 == null ? 0 : f11.hashCode())) * 31;
            Float f12 = this.dy;
            int iHashCode6 = (((iHashCode5 + (f12 == null ? 0 : f12.hashCode())) * 31) + Boolean.hashCode(this.animate)) * 31;
            String str2 = this.condition;
            return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ScrollTo(target=" + this.target + ", direction=" + this.direction + ", index=" + this.index + ", offset=" + this.offset + ", dx=" + this.dx + ", dy=" + this.dy + ", animate=" + this.animate + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ ScrollTo(String str, String str2, Integer num, Float f10, Float f11, Float f12, boolean z10, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : f10, (i10 & 16) != 0 ? null : f11, (i10 & 32) != 0 ? null : f12, (i10 & 64) != 0 ? true : z10, (i10 & 128) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScrollTo(String target, String str, Integer num, Float f10, Float f11, Float f12, boolean z10, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
            this.direction = str;
            this.index = num;
            this.offset = f10;
            this.dx = f11;
            this.dy = f12;
            this.animate = z10;
            this.condition = str2;
        }

        public static /* synthetic */ void getAnimate$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDirection$annotations() {
        }

        public static /* synthetic */ void getDx$annotations() {
        }

        public static /* synthetic */ void getDy$annotations() {
        }

        public static /* synthetic */ void getIndex$annotations() {
        }

        public static /* synthetic */ void getOffset$annotations() {
        }

        public static /* synthetic */ void getTarget$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "actions", "", "condition", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getActions", "getActions$annotations", "()V", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Sequence extends Action {
        private final List<Action> actions;
        private final String condition;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final p739yb.AAnYcst[] $childSerializers = {new Cb.N1vNRFSd(Action.INSTANCE.serializer()), null};

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Sequence$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Sequence(int i10, List list, String str, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Sequence$$serializer.INSTANCE.getDescriptor());
            }
            this.actions = list;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Sequence copy$default(Sequence sequence, List list, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = sequence.actions;
            }
            if ((i10 & 2) != 0) {
                str = sequence.condition;
            }
            return sequence.copy(list, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Sequence self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.wtGiK9b(serialDesc, 0, $childSerializers[0], self.actions);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        public final List<Action> component1() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Sequence copy(List<? extends Action> actions, String condition) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            return new Sequence(actions, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sequence)) {
                return false;
            }
            Sequence sequence = (Sequence) other;
            return Intrinsics.areEqual(this.actions, sequence.actions) && Intrinsics.areEqual(this.condition, sequence.condition);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final String getCondition() {
            return this.condition;
        }

        public int hashCode() {
            int iHashCode = this.actions.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Sequence(actions=" + this.actions + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Sequence(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i10 & 2) != 0 ? null : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Sequence(List<? extends Action> actions, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions = actions;
            this.condition = str;
        }

        public static /* synthetic */ void getActions$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010$\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\u0017¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "key", "value", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "getKey$annotations", "()V", "getValue", "getValue$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetState extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String key;
        private final String value;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$SetState$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SetState(int i10, String str, String str2, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$SetState$$serializer.INSTANCE.getDescriptor());
            }
            this.key = str;
            this.value = str2;
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ SetState copy$default(SetState setState, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = setState.key;
            }
            if ((i10 & 2) != 0) {
                str2 = setState.value;
            }
            if ((i10 & 4) != 0) {
                str3 = setState.condition;
            }
            return setState.copy(str, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(SetState self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.key);
            output.c1pvtY(serialDesc, 1, self.value);
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final SetState copy(String key, String value, String condition) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return new SetState(key, value, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetState)) {
                return false;
            }
            SetState setState = (SetState) other;
            return Intrinsics.areEqual(this.key, setState.key) && Intrinsics.areEqual(this.value, setState.value) && Intrinsics.areEqual(this.condition, setState.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = ((this.key.hashCode() * 31) + this.value.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "SetState(key=" + this.key + ", value=" + this.value + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ SetState(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetState(String key, String value, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getKey$annotations() {
        }

        public static /* synthetic */ void getValue$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002@?BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\u000b\u0010\fBm\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010\"Jf\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010\u001cR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010.\u0012\u0004\b3\u00101\u001a\u0004\b2\u0010\u001cR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b5\u00101\u001a\u0004\b4\u0010\u001cR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b9\u00101\u001a\u0004\b8\u0010\u001cR&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010:\u0012\u0004\b<\u00101\u001a\u0004\b;\u0010\"R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010:\u0012\u0004\b>\u00101\u001a\u0004\b=\u0010\"¨\u0006A"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "title", "message", "confirmText", "cancelText", "condition", "", "onConfirm", "onCancel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "()V", "getMessage", "getMessage$annotations", "getConfirmText", "getConfirmText$annotations", "getCancelText", "getCancelText$annotations", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnConfirm", "getOnConfirm$annotations", "getOnCancel", "getOnCancel$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowDialog extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String cancelText;
        private final String condition;
        private final String confirmText;
        private final String message;
        private final List<Action> onCancel;
        private final List<Action> onConfirm;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$ShowDialog$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, null, null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ShowDialog(int i10, String str, String str2, String str3, String str4, String str5, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$ShowDialog$$serializer.INSTANCE.getDescriptor());
            }
            this.title = str;
            this.message = str2;
            if ((i10 & 4) == 0) {
                this.confirmText = "OK";
            } else {
                this.confirmText = str3;
            }
            if ((i10 & 8) == 0) {
                this.cancelText = null;
            } else {
                this.cancelText = str4;
            }
            if ((i10 & 16) == 0) {
                this.condition = null;
            } else {
                this.condition = str5;
            }
            if ((i10 & 32) == 0) {
                this.onConfirm = CollectionsKt.emptyList();
            } else {
                this.onConfirm = list;
            }
            if ((i10 & 64) == 0) {
                this.onCancel = CollectionsKt.emptyList();
            } else {
                this.onCancel = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowDialog copy$default(ShowDialog showDialog, String str, String str2, String str3, String str4, String str5, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = showDialog.title;
            }
            if ((i10 & 2) != 0) {
                str2 = showDialog.message;
            }
            if ((i10 & 4) != 0) {
                str3 = showDialog.confirmText;
            }
            if ((i10 & 8) != 0) {
                str4 = showDialog.cancelText;
            }
            if ((i10 & 16) != 0) {
                str5 = showDialog.condition;
            }
            if ((i10 & 32) != 0) {
                list = showDialog.onConfirm;
            }
            if ((i10 & 64) != 0) {
                list2 = showDialog.onCancel;
            }
            List list3 = list;
            List list4 = list2;
            String str6 = str5;
            String str7 = str3;
            return showDialog.copy(str, str2, str7, str4, str6, list3, list4);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ShowDialog self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.title);
            output.c1pvtY(serialDesc, 1, self.message);
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.confirmText, "OK")) {
                output.c1pvtY(serialDesc, 2, self.confirmText);
            }
            if (output.rtsRj(serialDesc, 3) || self.cancelText != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.cancelText);
            }
            if (output.rtsRj(serialDesc, 4) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 5) || !Intrinsics.areEqual(self.onConfirm, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.onConfirm);
            }
            if (!output.rtsRj(serialDesc, 6) && Intrinsics.areEqual(self.onCancel, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 6, aAnYcstArr[6], self.onCancel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmText() {
            return this.confirmText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCancelText() {
            return this.cancelText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component6() {
            return this.onConfirm;
        }

        public final List<Action> component7() {
            return this.onCancel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowDialog)) {
                return false;
            }
            ShowDialog showDialog = (ShowDialog) other;
            return Intrinsics.areEqual(this.title, showDialog.title) && Intrinsics.areEqual(this.message, showDialog.message) && Intrinsics.areEqual(this.confirmText, showDialog.confirmText) && Intrinsics.areEqual(this.cancelText, showDialog.cancelText) && Intrinsics.areEqual(this.condition, showDialog.condition) && Intrinsics.areEqual(this.onConfirm, showDialog.onConfirm) && Intrinsics.areEqual(this.onCancel, showDialog.onCancel);
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getConfirmText() {
            return this.confirmText;
        }

        public final String getMessage() {
            return this.message;
        }

        public final List<Action> getOnCancel() {
            return this.onCancel;
        }

        public final List<Action> getOnConfirm() {
            return this.onConfirm;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.confirmText.hashCode()) * 31;
            String str = this.cancelText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.condition;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onConfirm.hashCode()) * 31) + this.onCancel.hashCode();
        }

        public String toString() {
            return "ShowDialog(title=" + this.title + ", message=" + this.message + ", confirmText=" + this.confirmText + ", cancelText=" + this.cancelText + ", condition=" + this.condition + ", onConfirm=" + this.onConfirm + ", onCancel=" + this.onCancel + ")";
        }

        public final ShowDialog copy(String title, String message, String confirmText, String cancelText, String condition, List<? extends Action> onConfirm, List<? extends Action> onCancel) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(confirmText, lOwuPvixBgDWa.XvNpCY);
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            return new ShowDialog(title, message, confirmText, cancelText, condition, onConfirm, onCancel);
        }

        public /* synthetic */ ShowDialog(String str, String str2, String str3, String str4, String str5, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? "OK" : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list, (i10 & 64) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowDialog(String title, String message, String confirmText, String str, String str2, List<? extends Action> onConfirm, List<? extends Action> onCancel) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(confirmText, "confirmText");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            this.title = title;
            this.message = message;
            this.confirmText = confirmText;
            this.cancelText = str;
            this.condition = str2;
            this.onConfirm = onConfirm;
            this.onCancel = onCancel;
        }

        public static /* synthetic */ void getCancelText$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getConfirmText$annotations() {
        }

        public static /* synthetic */ void getMessage$annotations() {
        }

        public static /* synthetic */ void getOnCancel$annotations() {
        }

        public static /* synthetic */ void getOnConfirm$annotations() {
        }

        public static /* synthetic */ void getTitle$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BE\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJN\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR,\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010\u001cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010*\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010\u001a¨\u00068"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "formId", "", "data", "", "actions", "condition", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFormId", "getFormId$annotations", "()V", "Ljava/util/Map;", "getData", "getData$annotations", "Ljava/util/List;", "getActions", "getActions$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SubmitDialog extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final List<Action> actions;
        private final String condition;
        private final Map<String, String> data;
        private final String formId;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$SubmitDialog$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            $childSerializers = new p739yb.AAnYcst[]{null, new QChIE25g(hUwff, hUwff), new Cb.N1vNRFSd(Action.INSTANCE.serializer()), null};
        }

        public SubmitDialog() {
            this((String) null, (Map) null, (List) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubmitDialog copy$default(SubmitDialog submitDialog, String str, Map map, List list, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = submitDialog.formId;
            }
            if ((i10 & 2) != 0) {
                map = submitDialog.data;
            }
            if ((i10 & 4) != 0) {
                list = submitDialog.actions;
            }
            if ((i10 & 8) != 0) {
                str2 = submitDialog.condition;
            }
            return submitDialog.copy(str, map, list, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(SubmitDialog self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            if (output.rtsRj(serialDesc, 0) || self.formId != null) {
                output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.formId);
            }
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.data, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.data);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.actions, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.actions);
            }
            if (!output.rtsRj(serialDesc, 3) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormId() {
            return this.formId;
        }

        public final Map<String, String> component2() {
            return this.data;
        }

        public final List<Action> component3() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final SubmitDialog copy(String formId, Map<String, String> data, List<? extends Action> actions, String condition) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(actions, "actions");
            return new SubmitDialog(formId, data, actions, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubmitDialog)) {
                return false;
            }
            SubmitDialog submitDialog = (SubmitDialog) other;
            return Intrinsics.areEqual(this.formId, submitDialog.formId) && Intrinsics.areEqual(this.data, submitDialog.data) && Intrinsics.areEqual(this.actions, submitDialog.actions) && Intrinsics.areEqual(this.condition, submitDialog.condition);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final Map<String, String> getData() {
            return this.data;
        }

        public final String getFormId() {
            return this.formId;
        }

        public int hashCode() {
            String str = this.formId;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.data.hashCode()) * 31) + this.actions.hashCode()) * 31;
            String str2 = this.condition;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SubmitDialog(formId=" + this.formId + ", data=" + this.data + ", actions=" + this.actions + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ SubmitDialog(int i10, String str, Map map, List list, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if ((i10 & 1) == 0) {
                this.formId = null;
            } else {
                this.formId = str;
            }
            if ((i10 & 2) == 0) {
                this.data = MapsKt.emptyMap();
            } else {
                this.data = map;
            }
            if ((i10 & 4) == 0) {
                this.actions = CollectionsKt.emptyList();
            } else {
                this.actions = list;
            }
            if ((i10 & 8) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public /* synthetic */ SubmitDialog(String str, Map map, List list, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubmitDialog(String str, Map<String, String> data, List<? extends Action> actions, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.formId = str;
            this.data = data;
            this.actions = actions;
            this.condition = str2;
        }

        public static /* synthetic */ void getActions$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getData$annotations() {
        }

        public static /* synthetic */ void getFormId$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010$\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\u0017¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "target", "id", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTarget", "getTarget$annotations", "()V", "getId", "getId$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TriggerAnimation extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String id;
        private final String target;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerAnimation;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$TriggerAnimation$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TriggerAnimation(int i10, String str, String str2, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$TriggerAnimation$$serializer.INSTANCE.getDescriptor());
            }
            this.target = str;
            this.id = str2;
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ TriggerAnimation copy$default(TriggerAnimation triggerAnimation, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = triggerAnimation.target;
            }
            if ((i10 & 2) != 0) {
                str2 = triggerAnimation.id;
            }
            if ((i10 & 4) != 0) {
                str3 = triggerAnimation.condition;
            }
            return triggerAnimation.copy(str, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(TriggerAnimation self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.target);
            output.c1pvtY(serialDesc, 1, self.id);
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final TriggerAnimation copy(String target, String id2, String condition) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(id2, "id");
            return new TriggerAnimation(target, id2, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TriggerAnimation)) {
                return false;
            }
            TriggerAnimation triggerAnimation = (TriggerAnimation) other;
            return Intrinsics.areEqual(this.target, triggerAnimation.target) && Intrinsics.areEqual(this.id, triggerAnimation.id) && Intrinsics.areEqual(this.condition, triggerAnimation.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTarget() {
            return this.target;
        }

        public int hashCode() {
            int iHashCode = ((this.target.hashCode() * 31) + this.id.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "TriggerAnimation(target=" + this.target + ", id=" + this.id + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ TriggerAnimation(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TriggerAnimation(String target, String id2, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(id2, "id");
            this.target = target;
            this.id = id2;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getId$annotations() {
        }

        public static /* synthetic */ void getTarget$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "stateKey", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStateKey", "getStateKey$annotations", "()V", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TriggerOnChange extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String stateKey;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$TriggerOnChange$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TriggerOnChange(int i10, String str, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$TriggerOnChange$$serializer.INSTANCE.getDescriptor());
            }
            this.stateKey = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public static /* synthetic */ TriggerOnChange copy$default(TriggerOnChange triggerOnChange, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = triggerOnChange.stateKey;
            }
            if ((i10 & 2) != 0) {
                str2 = triggerOnChange.condition;
            }
            return triggerOnChange.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(TriggerOnChange self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.stateKey);
            if (!output.rtsRj(serialDesc, 1) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateKey() {
            return this.stateKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final TriggerOnChange copy(String stateKey, String condition) {
            Intrinsics.checkNotNullParameter(stateKey, "stateKey");
            return new TriggerOnChange(stateKey, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TriggerOnChange)) {
                return false;
            }
            TriggerOnChange triggerOnChange = (TriggerOnChange) other;
            return Intrinsics.areEqual(this.stateKey, triggerOnChange.stateKey) && Intrinsics.areEqual(this.condition, triggerOnChange.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getStateKey() {
            return this.stateKey;
        }

        public int hashCode() {
            int iHashCode = this.stateKey.hashCode() * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "TriggerOnChange(stateKey=" + this.stateKey + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ TriggerOnChange(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TriggerOnChange(String stateKey, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(stateKey, "stateKey");
            this.stateKey = stateKey;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getStateKey$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b/\u0010+\u001a\u0004\b.\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010(\u0012\u0004\b1\u0010+\u001a\u0004\b0\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010(\u0012\u0004\b3\u0010+\u001a\u0004\b2\u0010\u0019¨\u00066"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "target", "input", "value", "stateMachine", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTarget", "getTarget$annotations", "()V", "getInput", "getInput$annotations", "getValue", "getValue$annotations", "getStateMachine", "getStateMachine$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TriggerRiveInput extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String input;
        private final String stateMachine;
        private final String target;
        private final String value;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerRiveInput;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$TriggerRiveInput$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TriggerRiveInput(int i10, String str, String str2, String str3, String str4, String str5, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$TriggerRiveInput$$serializer.INSTANCE.getDescriptor());
            }
            this.target = str;
            this.input = str2;
            if ((i10 & 4) == 0) {
                this.value = null;
            } else {
                this.value = str3;
            }
            if ((i10 & 8) == 0) {
                this.stateMachine = null;
            } else {
                this.stateMachine = str4;
            }
            if ((i10 & 16) == 0) {
                this.condition = null;
            } else {
                this.condition = str5;
            }
        }

        public static /* synthetic */ TriggerRiveInput copy$default(TriggerRiveInput triggerRiveInput, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = triggerRiveInput.target;
            }
            if ((i10 & 2) != 0) {
                str2 = triggerRiveInput.input;
            }
            if ((i10 & 4) != 0) {
                str3 = triggerRiveInput.value;
            }
            if ((i10 & 8) != 0) {
                str4 = triggerRiveInput.stateMachine;
            }
            if ((i10 & 16) != 0) {
                str5 = triggerRiveInput.condition;
            }
            String str6 = str5;
            String str7 = str3;
            return triggerRiveInput.copy(str, str2, str7, str4, str6);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(TriggerRiveInput self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.target);
            output.c1pvtY(serialDesc, 1, self.input);
            if (output.rtsRj(serialDesc, 2) || self.value != null) {
                output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.value);
            }
            if (output.rtsRj(serialDesc, 3) || self.stateMachine != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.stateMachine);
            }
            if (!output.rtsRj(serialDesc, 4) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStateMachine() {
            return this.stateMachine;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final TriggerRiveInput copy(String target, String input, String value, String stateMachine, String condition) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(input, "input");
            return new TriggerRiveInput(target, input, value, stateMachine, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TriggerRiveInput)) {
                return false;
            }
            TriggerRiveInput triggerRiveInput = (TriggerRiveInput) other;
            return Intrinsics.areEqual(this.target, triggerRiveInput.target) && Intrinsics.areEqual(this.input, triggerRiveInput.input) && Intrinsics.areEqual(this.value, triggerRiveInput.value) && Intrinsics.areEqual(this.stateMachine, triggerRiveInput.stateMachine) && Intrinsics.areEqual(this.condition, triggerRiveInput.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getInput() {
            return this.input;
        }

        public final String getStateMachine() {
            return this.stateMachine;
        }

        public final String getTarget() {
            return this.target;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = ((this.target.hashCode() * 31) + this.input.hashCode()) * 31;
            String str = this.value;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.stateMachine;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.condition;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "TriggerRiveInput(target=" + this.target + ", input=" + this.input + ", value=" + this.value + ", stateMachine=" + this.stateMachine + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ TriggerRiveInput(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TriggerRiveInput(String target, String input, String str, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(input, "input");
            this.target = target;
            this.input = input;
            this.value = str;
            this.stateMachine = str2;
            this.condition = str3;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getInput$annotations() {
        }

        public static /* synthetic */ void getStateMachine$annotations() {
        }

        public static /* synthetic */ void getTarget$annotations() {
        }

        public static /* synthetic */ void getValue$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJN\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u001bR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00103\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001fR \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00103\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010+\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u001b¨\u0006<"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "field", "regex", "errorMessage", "", "validateOnInput", "validateOnClick", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getField", "getField$annotations", "()V", "getRegex", "getRegex$annotations", "getErrorMessage", "getErrorMessage$annotations", "Z", "getValidateOnInput", "getValidateOnInput$annotations", "getValidateOnClick", "getValidateOnClick$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Validate extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String errorMessage;
        private final String field;
        private final String regex;
        private final boolean validateOnClick;
        private final boolean validateOnInput;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Validate$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Validate(int i10, String str, String str2, String str3, boolean z10, boolean z11, String str4, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (7 != (i10 & 7)) {
                Q5YIo.eszJ2B0a(i10, 7, Action$Validate$$serializer.INSTANCE.getDescriptor());
            }
            this.field = str;
            this.regex = str2;
            this.errorMessage = str3;
            if ((i10 & 8) == 0) {
                this.validateOnInput = true;
            } else {
                this.validateOnInput = z10;
            }
            if ((i10 & 16) == 0) {
                this.validateOnClick = false;
            } else {
                this.validateOnClick = z11;
            }
            if ((i10 & 32) == 0) {
                this.condition = null;
            } else {
                this.condition = str4;
            }
        }

        public static /* synthetic */ Validate copy$default(Validate validate, String str, String str2, String str3, boolean z10, boolean z11, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = validate.field;
            }
            if ((i10 & 2) != 0) {
                str2 = validate.regex;
            }
            if ((i10 & 4) != 0) {
                str3 = validate.errorMessage;
            }
            if ((i10 & 8) != 0) {
                z10 = validate.validateOnInput;
            }
            if ((i10 & 16) != 0) {
                z11 = validate.validateOnClick;
            }
            if ((i10 & 32) != 0) {
                str4 = validate.condition;
            }
            boolean z12 = z11;
            String str5 = str4;
            return validate.copy(str, str2, str3, z10, z12, str5);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Validate self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.field);
            output.c1pvtY(serialDesc, 1, self.regex);
            output.c1pvtY(serialDesc, 2, self.errorMessage);
            if (output.rtsRj(serialDesc, 3) || !self.validateOnInput) {
                output.nyeBEo(serialDesc, 3, self.validateOnInput);
            }
            if (output.rtsRj(serialDesc, 4) || self.validateOnClick) {
                output.nyeBEo(serialDesc, 4, self.validateOnClick);
            }
            if (!output.rtsRj(serialDesc, 5) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getField() {
            return this.field;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRegex() {
            return this.regex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getValidateOnInput() {
            return this.validateOnInput;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getValidateOnClick() {
            return this.validateOnClick;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Validate copy(String field, String regex, String errorMessage, boolean validateOnInput, boolean validateOnClick, String condition) {
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new Validate(field, regex, errorMessage, validateOnInput, validateOnClick, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Validate)) {
                return false;
            }
            Validate validate = (Validate) other;
            return Intrinsics.areEqual(this.field, validate.field) && Intrinsics.areEqual(this.regex, validate.regex) && Intrinsics.areEqual(this.errorMessage, validate.errorMessage) && this.validateOnInput == validate.validateOnInput && this.validateOnClick == validate.validateOnClick && Intrinsics.areEqual(this.condition, validate.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getField() {
            return this.field;
        }

        public final String getRegex() {
            return this.regex;
        }

        public final boolean getValidateOnClick() {
            return this.validateOnClick;
        }

        public final boolean getValidateOnInput() {
            return this.validateOnInput;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.field.hashCode() * 31) + this.regex.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.validateOnInput)) * 31) + Boolean.hashCode(this.validateOnClick)) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Validate(field=" + this.field + ", regex=" + this.regex + ", errorMessage=" + this.errorMessage + ", validateOnInput=" + this.validateOnInput + ", validateOnClick=" + this.validateOnClick + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Validate(String str, String str2, String str3, boolean z10, boolean z11, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i10 & 8) != 0 ? true : z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? null : str4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Validate(String field, String regex, String errorMessage, boolean z10, boolean z11, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.field = field;
            this.regex = regex;
            this.errorMessage = errorMessage;
            this.validateOnInput = z10;
            this.validateOnClick = z11;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getErrorMessage$annotations() {
        }

        public static /* synthetic */ void getField$annotations() {
        }

        public static /* synthetic */ void getRegex$annotations() {
        }

        public static /* synthetic */ void getValidateOnClick$annotations() {
        }

        public static /* synthetic */ void getValidateOnInput$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B-\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ6\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0019R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010+\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010\u001b¨\u00062"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "", "pattern", "", "type", "condition", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPattern", "getPattern$annotations", "()V", "Ljava/lang/String;", "getType", "getType$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Vibrate extends Action {
        private final String condition;
        private final List<Long> pattern;
        private final String type;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final p739yb.AAnYcst[] $childSerializers = {new Cb.N1vNRFSd(YcaGN.eszJ2B0a), null, null};

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Vibrate$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Vibrate() {
            this((List) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Vibrate copy$default(Vibrate vibrate, List list, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = vibrate.pattern;
            }
            if ((i10 & 2) != 0) {
                str = vibrate.type;
            }
            if ((i10 & 4) != 0) {
                str2 = vibrate.condition;
            }
            return vibrate.copy(list, str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Vibrate self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            if (output.rtsRj(serialDesc, 0) || !Intrinsics.areEqual(self.pattern, CollectionsKt.listOf(100L))) {
                output.wtGiK9b(serialDesc, 0, aAnYcstArr[0], self.pattern);
            }
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.type, "medium")) {
                output.c1pvtY(serialDesc, 1, self.type);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        public final List<Long> component1() {
            return this.pattern;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Vibrate copy(List<Long> pattern, String type, String condition) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Vibrate(pattern, type, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vibrate)) {
                return false;
            }
            Vibrate vibrate = (Vibrate) other;
            return Intrinsics.areEqual(this.pattern, vibrate.pattern) && Intrinsics.areEqual(this.type, vibrate.type) && Intrinsics.areEqual(this.condition, vibrate.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final List<Long> getPattern() {
            return this.pattern;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((this.pattern.hashCode() * 31) + this.type.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Vibrate(pattern=" + this.pattern + ", type=" + this.type + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Vibrate(int i10, List list, String str, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            this.pattern = (i10 & 1) == 0 ? CollectionsKt.listOf(100L) : list;
            if ((i10 & 2) == 0) {
                this.type = "medium";
            } else {
                this.type = str;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        public /* synthetic */ Vibrate(List list, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? CollectionsKt.listOf(100L) : list, (i10 & 2) != 0 ? "medium" : str, (i10 & 4) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Vibrate(List<Long> pattern, String type, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(type, "type");
            this.pattern = pattern;
            this.type = type;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getPattern$annotations() {
        }

        public static /* synthetic */ void getType$annotations() {
        }
    }

    public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
        return new p739yb.Bv3FS("com.paytm.sprint.sdk.sdui.actions.Action", Reflection.getOrCreateKotlinClass(Action.class), new KClass[]{Reflection.getOrCreateKotlinClass(Condition.class), Reflection.getOrCreateKotlinClass(CopyToClipboard.class), Reflection.getOrCreateKotlinClass(CustomSprintAction.class), Reflection.getOrCreateKotlinClass(Debounce.class), Reflection.getOrCreateKotlinClass(Deeplink.class), Reflection.getOrCreateKotlinClass(Delay.class), Reflection.getOrCreateKotlinClass(DispatchEvent.class), Reflection.getOrCreateKotlinClass(Emit.class), Reflection.getOrCreateKotlinClass(FinishHost.class), Reflection.getOrCreateKotlinClass(GoBack.class), Reflection.getOrCreateKotlinClass(HttpRequest.class), Reflection.getOrCreateKotlinClass(Log.class), Reflection.getOrCreateKotlinClass(Loop.class), Reflection.getOrCreateKotlinClass(OpenSprintBottomSheet.class), Reflection.getOrCreateKotlinClass(OpenSprintDeeplink.class), Reflection.getOrCreateKotlinClass(OpenSprintDialog.class), Reflection.getOrCreateKotlinClass(OpenSprintUI.class), Reflection.getOrCreateKotlinClass(Parallel.class), Reflection.getOrCreateKotlinClass(RequestFocus.class), Reflection.getOrCreateKotlinClass(ResetForm.class), Reflection.getOrCreateKotlinClass(ScrollTo.class), Reflection.getOrCreateKotlinClass(Sequence.class), Reflection.getOrCreateKotlinClass(SetState.class), Reflection.getOrCreateKotlinClass(ShowDialog.class), Reflection.getOrCreateKotlinClass(ShowToast.class), Reflection.getOrCreateKotlinClass(SubmitDialog.class), Reflection.getOrCreateKotlinClass(SubmitForm.class), Reflection.getOrCreateKotlinClass(Switch.class), Reflection.getOrCreateKotlinClass(TriggerAnimation.class), Reflection.getOrCreateKotlinClass(TriggerOnChange.class), Reflection.getOrCreateKotlinClass(TriggerRiveInput.class), Reflection.getOrCreateKotlinClass(Validate.class), Reflection.getOrCreateKotlinClass(ValidateForm.class), Reflection.getOrCreateKotlinClass(Vibrate.class)}, new p739yb.AAnYcst[]{Action$Condition$$serializer.INSTANCE, Action$CopyToClipboard$$serializer.INSTANCE, Action$CustomSprintAction$$serializer.INSTANCE, Action$Debounce$$serializer.INSTANCE, Action$Deeplink$$serializer.INSTANCE, Action$Delay$$serializer.INSTANCE, Action$DispatchEvent$$serializer.INSTANCE, Action$Emit$$serializer.INSTANCE, Action$FinishHost$$serializer.INSTANCE, Action$GoBack$$serializer.INSTANCE, Action$HttpRequest$$serializer.INSTANCE, Action$Log$$serializer.INSTANCE, Action$Loop$$serializer.INSTANCE, Action$OpenSprintBottomSheet$$serializer.INSTANCE, Action$OpenSprintDeeplink$$serializer.INSTANCE, Action$OpenSprintDialog$$serializer.INSTANCE, Action$OpenSprintUI$$serializer.INSTANCE, Action$Parallel$$serializer.INSTANCE, Action$RequestFocus$$serializer.INSTANCE, Action$ResetForm$$serializer.INSTANCE, Action$ScrollTo$$serializer.INSTANCE, Action$Sequence$$serializer.INSTANCE, Action$SetState$$serializer.INSTANCE, Action$ShowDialog$$serializer.INSTANCE, Action$ShowToast$$serializer.INSTANCE, Action$SubmitDialog$$serializer.INSTANCE, Action$SubmitForm$$serializer.INSTANCE, Action$Switch$$serializer.INSTANCE, Action$TriggerAnimation$$serializer.INSTANCE, Action$TriggerOnChange$$serializer.INSTANCE, Action$TriggerRiveInput$$serializer.INSTANCE, Action$Validate$$serializer.INSTANCE, Action$ValidateForm$$serializer.INSTANCE, Action$Vibrate$$serializer.INSTANCE}, new Annotation[0]);
    }

    public final boolean getFromCaller() {
        return this.fromCaller;
    }

    public final void setFromCaller(boolean z10) {
        this.fromCaller = z10;
    }

    private Action() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J:\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0019R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001bR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010'\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010'\u0012\u0004\b1\u0010*\u001a\u0004\b0\u0010\u0019¨\u00064"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "value", "", "showToast", "toastMessage", "condition", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "getValue$annotations", "()V", "Z", "getShowToast", "getShowToast$annotations", "getToastMessage", "getToastMessage$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CopyToClipboard extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final boolean showToast;
        private final String toastMessage;
        private final String value;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$CopyToClipboard$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CopyToClipboard(int i10, String str, boolean z10, String str2, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$CopyToClipboard$$serializer.INSTANCE.getDescriptor());
            }
            this.value = str;
            if ((i10 & 2) == 0) {
                this.showToast = true;
            } else {
                this.showToast = z10;
            }
            if ((i10 & 4) == 0) {
                this.toastMessage = "Copied to clipboard";
            } else {
                this.toastMessage = str2;
            }
            if ((i10 & 8) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ CopyToClipboard copy$default(CopyToClipboard copyToClipboard, String str, boolean z10, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = copyToClipboard.value;
            }
            if ((i10 & 2) != 0) {
                z10 = copyToClipboard.showToast;
            }
            if ((i10 & 4) != 0) {
                str2 = copyToClipboard.toastMessage;
            }
            if ((i10 & 8) != 0) {
                str3 = copyToClipboard.condition;
            }
            return copyToClipboard.copy(str, z10, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(CopyToClipboard self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.value);
            if (output.rtsRj(serialDesc, 1) || !self.showToast) {
                output.nyeBEo(serialDesc, 1, self.showToast);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.toastMessage, "Copied to clipboard")) {
                output.c1pvtY(serialDesc, 2, self.toastMessage);
            }
            if (!output.rtsRj(serialDesc, 3) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowToast() {
            return this.showToast;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getToastMessage() {
            return this.toastMessage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final CopyToClipboard copy(String value, boolean showToast, String toastMessage, String condition) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
            return new CopyToClipboard(value, showToast, toastMessage, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CopyToClipboard)) {
                return false;
            }
            CopyToClipboard copyToClipboard = (CopyToClipboard) other;
            return Intrinsics.areEqual(this.value, copyToClipboard.value) && this.showToast == copyToClipboard.showToast && Intrinsics.areEqual(this.toastMessage, copyToClipboard.toastMessage) && Intrinsics.areEqual(this.condition, copyToClipboard.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final boolean getShowToast() {
            return this.showToast;
        }

        public final String getToastMessage() {
            return this.toastMessage;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = ((((this.value.hashCode() * 31) + Boolean.hashCode(this.showToast)) * 31) + this.toastMessage.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "CopyToClipboard(value=" + this.value + ", showToast=" + this.showToast + ", toastMessage=" + this.toastMessage + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ CopyToClipboard(String str, boolean z10, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? "Copied to clipboard" : str2, (i10 & 8) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CopyToClipboard(String value, boolean z10, String toastMessage, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
            this.value = value;
            this.showToast = z10;
            this.toastMessage = toastMessage;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getShowToast$annotations() {
        }

        public static /* synthetic */ void getToastMessage$annotations() {
        }

        public static /* synthetic */ void getValue$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBE\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J<\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0018R,\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010&\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010\u0018¨\u00061"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", GAUtil.EVENT, "", "payload", "condition", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEvent", "getEvent$annotations", "()V", "Ljava/util/Map;", "getPayload", "getPayload$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DispatchEvent extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String event;
        private final Map<String, String> payload;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$DispatchEvent$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            $childSerializers = new p739yb.AAnYcst[]{null, new QChIE25g(hUwff, hUwff), null};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ DispatchEvent(int i10, String str, Map map, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$DispatchEvent$$serializer.INSTANCE.getDescriptor());
            }
            this.event = str;
            if ((i10 & 2) == 0) {
                this.payload = MapsKt.emptyMap();
            } else {
                this.payload = map;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DispatchEvent copy$default(DispatchEvent dispatchEvent, String str, Map map, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dispatchEvent.event;
            }
            if ((i10 & 2) != 0) {
                map = dispatchEvent.payload;
            }
            if ((i10 & 4) != 0) {
                str2 = dispatchEvent.condition;
            }
            return dispatchEvent.copy(str, map, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(DispatchEvent self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.event);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.payload, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.payload);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        public final Map<String, String> component2() {
            return this.payload;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final DispatchEvent copy(String event, Map<String, String> payload, String condition) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new DispatchEvent(event, payload, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DispatchEvent)) {
                return false;
            }
            DispatchEvent dispatchEvent = (DispatchEvent) other;
            return Intrinsics.areEqual(this.event, dispatchEvent.event) && Intrinsics.areEqual(this.payload, dispatchEvent.payload) && Intrinsics.areEqual(this.condition, dispatchEvent.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getEvent() {
            return this.event;
        }

        public final Map<String, String> getPayload() {
            return this.payload;
        }

        public int hashCode() {
            int iHashCode = ((this.event.hashCode() * 31) + this.payload.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "DispatchEvent(event=" + this.event + ", payload=" + this.payload + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ DispatchEvent(String str, Map map, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DispatchEvent(String event, Map<String, String> payload, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.event = event;
            this.payload = payload;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getEvent$annotations() {
        }

        public static /* synthetic */ void getPayload$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBE\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J<\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0018R,\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010&\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010\u0018¨\u00061"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", GAUtil.EVENT, "", "payload", "condition", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEvent", "getEvent$annotations", "()V", "Ljava/util/Map;", "getPayload", "getPayload$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Emit extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String event;
        private final Map<String, String> payload;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Emit$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            $childSerializers = new p739yb.AAnYcst[]{null, new QChIE25g(hUwff, hUwff), null};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Emit(int i10, String str, Map map, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Emit$$serializer.INSTANCE.getDescriptor());
            }
            this.event = str;
            if ((i10 & 2) == 0) {
                this.payload = MapsKt.emptyMap();
            } else {
                this.payload = map;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Emit copy$default(Emit emit, String str, Map map, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emit.event;
            }
            if ((i10 & 2) != 0) {
                map = emit.payload;
            }
            if ((i10 & 4) != 0) {
                str2 = emit.condition;
            }
            return emit.copy(str, map, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Emit self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.event);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.payload, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.payload);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        public final Map<String, String> component2() {
            return this.payload;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Emit copy(String event, Map<String, String> payload, String condition) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new Emit(event, payload, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Emit)) {
                return false;
            }
            Emit emit = (Emit) other;
            return Intrinsics.areEqual(this.event, emit.event) && Intrinsics.areEqual(this.payload, emit.payload) && Intrinsics.areEqual(this.condition, emit.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getEvent() {
            return this.event;
        }

        public final Map<String, String> getPayload() {
            return this.payload;
        }

        public int hashCode() {
            int iHashCode = ((this.event.hashCode() * 31) + this.payload.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Emit(event=" + this.event + ", payload=" + this.payload + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Emit(String str, Map map, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Emit(String str, Map<String, String> payload, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, tqdchUKWAvwgVj.DVuDryDACkdtyvl);
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.event = str;
            this.payload = payload;
            this.condition = str2;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getEvent$annotations() {
        }

        public static /* synthetic */ void getPayload$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010$\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\u0017¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "message", "level", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "()V", "getLevel", "getLevel$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Log extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String level;
        private final String message;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Log$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Log$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Log(int i10, String str, String str2, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Log$$serializer.INSTANCE.getDescriptor());
            }
            this.message = str;
            if ((i10 & 2) == 0) {
                this.level = p497q7.SFMiYa.KEY_SEATS_INFO;
            } else {
                this.level = str2;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ Log copy$default(Log log, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = log.message;
            }
            if ((i10 & 2) != 0) {
                str2 = log.level;
            }
            if ((i10 & 4) != 0) {
                str3 = log.condition;
            }
            return log.copy(str, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Log self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.message);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.level, p497q7.SFMiYa.KEY_SEATS_INFO)) {
                output.c1pvtY(serialDesc, 1, self.level);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Log copy(String message, String level, String condition) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(level, "level");
            return new Log(message, level, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Log)) {
                return false;
            }
            Log log = (Log) other;
            return Intrinsics.areEqual(this.message, log.message) && Intrinsics.areEqual(this.level, log.level) && Intrinsics.areEqual(this.condition, log.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getLevel() {
            return this.level;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = ((this.message.hashCode() * 31) + this.level.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Log(message=" + this.message + ", level=" + this.level + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Log(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? p497q7.SFMiYa.KEY_SEATS_INFO : str2, (i10 & 4) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Log(String message, String level, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(level, "level");
            this.message = message;
            this.level = level;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getLevel$annotations() {
        }

        public static /* synthetic */ void getMessage$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010$\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\u0017¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "message", "duration", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "()V", "getDuration", "getDuration$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowToast extends Action {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String condition;
        private final String duration;
        private final String message;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$ShowToast$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ShowToast(int i10, String str, String str2, String str3, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$ShowToast$$serializer.INSTANCE.getDescriptor());
            }
            this.message = str;
            if ((i10 & 2) == 0) {
                this.duration = "short";
            } else {
                this.duration = str2;
            }
            if ((i10 & 4) == 0) {
                this.condition = null;
            } else {
                this.condition = str3;
            }
        }

        public static /* synthetic */ ShowToast copy$default(ShowToast showToast, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = showToast.message;
            }
            if ((i10 & 2) != 0) {
                str2 = showToast.duration;
            }
            if ((i10 & 4) != 0) {
                str3 = showToast.condition;
            }
            return showToast.copy(str, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ShowToast self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.message);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.duration, "short")) {
                output.c1pvtY(serialDesc, 1, self.duration);
            }
            if (!output.rtsRj(serialDesc, 2) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final ShowToast copy(String message, String duration, String condition) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(duration, "duration");
            return new ShowToast(message, duration, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowToast)) {
                return false;
            }
            ShowToast showToast = (ShowToast) other;
            return Intrinsics.areEqual(this.message, showToast.message) && Intrinsics.areEqual(this.duration, showToast.duration) && Intrinsics.areEqual(this.condition, showToast.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDuration() {
            return this.duration;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = ((this.message.hashCode() * 31) + this.duration.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ShowToast(message=" + this.message + ", duration=" + this.duration + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ ShowToast(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? "short" : str2, (i10 & 4) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowToast(String message, String duration, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(duration, "duration");
            this.message = message;
            this.duration = duration;
            this.condition = str;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDuration$annotations() {
        }

        public static /* synthetic */ void getMessage$annotations() {
        }
    }

    public /* synthetic */ Action(int i10, FjjWA4N fjjWA4N) {
        this.fromCaller = false;
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bBE\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ:\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0018R&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010*\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010\u001a¨\u00061"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "condition", "", "thenActions", "elseActions", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCondition", "getCondition$annotations", "()V", "Ljava/util/List;", "getThenActions", "getThenActions$annotations", "getElseActions", "getElseActions$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Condition extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final List<Action> elseActions;
        private final List<Action> thenActions;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Condition$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Condition(int i10, String str, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Condition$$serializer.INSTANCE.getDescriptor());
            }
            this.condition = str;
            if ((i10 & 2) == 0) {
                this.thenActions = CollectionsKt.emptyList();
            } else {
                this.thenActions = list;
            }
            if ((i10 & 4) == 0) {
                this.elseActions = CollectionsKt.emptyList();
            } else {
                this.elseActions = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Condition copy$default(Condition condition, String str, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = condition.condition;
            }
            if ((i10 & 2) != 0) {
                list = condition.thenActions;
            }
            if ((i10 & 4) != 0) {
                list2 = condition.elseActions;
            }
            return condition.copy(str, list, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Condition self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.condition);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.thenActions, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.thenActions);
            }
            if (!output.rtsRj(serialDesc, 2) && Intrinsics.areEqual(self.elseActions, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.elseActions);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component2() {
            return this.thenActions;
        }

        public final List<Action> component3() {
            return this.elseActions;
        }

        public final Condition copy(String condition, List<? extends Action> thenActions, List<? extends Action> elseActions) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(thenActions, "thenActions");
            Intrinsics.checkNotNullParameter(elseActions, "elseActions");
            return new Condition(condition, thenActions, elseActions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Condition)) {
                return false;
            }
            Condition condition = (Condition) other;
            return Intrinsics.areEqual(this.condition, condition.condition) && Intrinsics.areEqual(this.thenActions, condition.thenActions) && Intrinsics.areEqual(this.elseActions, condition.elseActions);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> getElseActions() {
            return this.elseActions;
        }

        public final List<Action> getThenActions() {
            return this.thenActions;
        }

        public int hashCode() {
            return (((this.condition.hashCode() * 31) + this.thenActions.hashCode()) * 31) + this.elseActions.hashCode();
        }

        public String toString() {
            return "Condition(condition=" + this.condition + ", thenActions=" + this.thenActions + ", elseActions=" + this.elseActions + ")";
        }

        public /* synthetic */ Condition(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Condition(String condition, List<? extends Action> thenActions, List<? extends Action> elseActions) {
            super(null);
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(thenActions, "thenActions");
            Intrinsics.checkNotNullParameter(elseActions, "elseActions");
            this.condition = condition;
            this.thenActions = thenActions;
            this.elseActions = elseActions;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getElseActions$annotations() {
        }

        public static /* synthetic */ void getThenActions$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0002LKB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB\u008b\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u008c\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00104\u0012\u0004\b9\u00107\u001a\u0004\b8\u0010\u001fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00104\u0012\u0004\b;\u00107\u001a\u0004\b:\u0010\u001fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00104\u0012\u0004\b=\u00107\u001a\u0004\b<\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b?\u00107\u001a\u0004\b>\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00104\u0012\u0004\bA\u00107\u001a\u0004\b@\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00104\u0012\u0004\bC\u00107\u001a\u0004\bB\u0010\u001fR,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010D\u0012\u0004\bF\u00107\u001a\u0004\bE\u0010'R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00104\u0012\u0004\bH\u00107\u001a\u0004\bG\u0010\u001fR\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u00104\u0012\u0004\bJ\u00107\u001a\u0004\bI\u0010\u001f¨\u0006M"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "layoutUrl", "dataUrl", "layoutUrlTag", "dataUrlTag", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "title", "", "params", "resultKey", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/Map;", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLayoutUrl", "getLayoutUrl$annotations", "()V", "getDataUrl", "getDataUrl$annotations", "getLayoutUrlTag", "getLayoutUrlTag$annotations", "getDataUrlTag", "getDataUrlTag$annotations", "getLayoutType", "getLayoutType$annotations", "getDataType", "getDataType$annotations", "getTitle", "getTitle$annotations", "Ljava/util/Map;", "getParams", "getParams$annotations", "getResultKey", "getResultKey$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSprintBottomSheet extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String dataType;
        private final String dataUrl;
        private final String dataUrlTag;
        private final String layoutType;
        private final String layoutUrl;
        private final String layoutUrlTag;
        private final Map<String, String> params;
        private final String resultKey;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$OpenSprintBottomSheet$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            $childSerializers = new p739yb.AAnYcst[]{null, null, null, null, null, null, null, new QChIE25g(hUwff, hUwff), null, null};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OpenSprintBottomSheet(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$OpenSprintBottomSheet$$serializer.INSTANCE.getDescriptor());
            }
            this.layoutUrl = str;
            this.dataUrl = str2;
            if ((i10 & 4) == 0) {
                this.layoutUrlTag = null;
            } else {
                this.layoutUrlTag = str3;
            }
            if ((i10 & 8) == 0) {
                this.dataUrlTag = null;
            } else {
                this.dataUrlTag = str4;
            }
            if ((i10 & 16) == 0) {
                this.layoutType = null;
            } else {
                this.layoutType = str5;
            }
            if ((i10 & 32) == 0) {
                this.dataType = null;
            } else {
                this.dataType = str6;
            }
            if ((i10 & 64) == 0) {
                this.title = null;
            } else {
                this.title = str7;
            }
            if ((i10 & 128) == 0) {
                this.params = MapsKt.emptyMap();
            } else {
                this.params = map;
            }
            if ((i10 & 256) == 0) {
                this.resultKey = "dialogResult";
            } else {
                this.resultKey = str8;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
                this.condition = null;
            } else {
                this.condition = str9;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OpenSprintBottomSheet copy$default(OpenSprintBottomSheet openSprintBottomSheet, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = openSprintBottomSheet.layoutUrl;
            }
            if ((i10 & 2) != 0) {
                str2 = openSprintBottomSheet.dataUrl;
            }
            if ((i10 & 4) != 0) {
                str3 = openSprintBottomSheet.layoutUrlTag;
            }
            if ((i10 & 8) != 0) {
                str4 = openSprintBottomSheet.dataUrlTag;
            }
            if ((i10 & 16) != 0) {
                str5 = openSprintBottomSheet.layoutType;
            }
            if ((i10 & 32) != 0) {
                str6 = openSprintBottomSheet.dataType;
            }
            if ((i10 & 64) != 0) {
                str7 = openSprintBottomSheet.title;
            }
            if ((i10 & 128) != 0) {
                map = openSprintBottomSheet.params;
            }
            if ((i10 & 256) != 0) {
                str8 = openSprintBottomSheet.resultKey;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str9 = openSprintBottomSheet.condition;
            }
            String str10 = str8;
            String str11 = str9;
            String str12 = str7;
            Map map2 = map;
            String str13 = str5;
            String str14 = str6;
            return openSprintBottomSheet.copy(str, str2, str3, str4, str13, str14, str12, map2, str10, str11);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(OpenSprintBottomSheet self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.layoutUrl);
            output.c1pvtY(serialDesc, 1, self.dataUrl);
            if (output.rtsRj(serialDesc, 2) || self.layoutUrlTag != null) {
                output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.layoutUrlTag);
            }
            if (output.rtsRj(serialDesc, 3) || self.dataUrlTag != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.dataUrlTag);
            }
            if (output.rtsRj(serialDesc, 4) || self.layoutType != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.layoutType);
            }
            if (output.rtsRj(serialDesc, 5) || self.dataType != null) {
                output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.dataType);
            }
            if (output.rtsRj(serialDesc, 6) || self.title != null) {
                output.uTIfLNK0(serialDesc, 6, HUwff.eszJ2B0a, self.title);
            }
            if (output.rtsRj(serialDesc, 7) || !Intrinsics.areEqual(self.params, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 7, aAnYcstArr[7], self.params);
            }
            if (output.rtsRj(serialDesc, 8) || !Intrinsics.areEqual(self.resultKey, "dialogResult")) {
                output.c1pvtY(serialDesc, 8, self.resultKey);
            }
            if (!output.rtsRj(serialDesc, 9) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 9, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLayoutUrl() {
            return this.layoutUrl;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDataUrl() {
            return this.dataUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLayoutUrlTag() {
            return this.layoutUrlTag;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDataUrlTag() {
            return this.dataUrlTag;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLayoutType() {
            return this.layoutType;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDataType() {
            return this.dataType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Map<String, String> component8() {
            return this.params;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getResultKey() {
            return this.resultKey;
        }

        public final OpenSprintBottomSheet copy(String layoutUrl, String dataUrl, String layoutUrlTag, String dataUrlTag, String layoutType, String dataType, String title, Map<String, String> params, String resultKey, String condition) {
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            return new OpenSprintBottomSheet(layoutUrl, dataUrl, layoutUrlTag, dataUrlTag, layoutType, dataType, title, params, resultKey, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenSprintBottomSheet)) {
                return false;
            }
            OpenSprintBottomSheet openSprintBottomSheet = (OpenSprintBottomSheet) other;
            return Intrinsics.areEqual(this.layoutUrl, openSprintBottomSheet.layoutUrl) && Intrinsics.areEqual(this.dataUrl, openSprintBottomSheet.dataUrl) && Intrinsics.areEqual(this.layoutUrlTag, openSprintBottomSheet.layoutUrlTag) && Intrinsics.areEqual(this.dataUrlTag, openSprintBottomSheet.dataUrlTag) && Intrinsics.areEqual(this.layoutType, openSprintBottomSheet.layoutType) && Intrinsics.areEqual(this.dataType, openSprintBottomSheet.dataType) && Intrinsics.areEqual(this.title, openSprintBottomSheet.title) && Intrinsics.areEqual(this.params, openSprintBottomSheet.params) && Intrinsics.areEqual(this.resultKey, openSprintBottomSheet.resultKey) && Intrinsics.areEqual(this.condition, openSprintBottomSheet.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDataType() {
            return this.dataType;
        }

        public final String getDataUrl() {
            return this.dataUrl;
        }

        public final String getDataUrlTag() {
            return this.dataUrlTag;
        }

        public final String getLayoutType() {
            return this.layoutType;
        }

        public final String getLayoutUrl() {
            return this.layoutUrl;
        }

        public final String getLayoutUrlTag() {
            return this.layoutUrlTag;
        }

        public final Map<String, String> getParams() {
            return this.params;
        }

        public final String getResultKey() {
            return this.resultKey;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.layoutUrl.hashCode() * 31) + this.dataUrl.hashCode()) * 31;
            String str = this.layoutUrlTag;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dataUrlTag;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.layoutType;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.dataType;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.title;
            int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.params.hashCode()) * 31) + this.resultKey.hashCode()) * 31;
            String str6 = this.condition;
            return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            return "OpenSprintBottomSheet(layoutUrl=" + this.layoutUrl + ", dataUrl=" + this.dataUrl + ", layoutUrlTag=" + this.layoutUrlTag + ", dataUrlTag=" + this.dataUrlTag + ", layoutType=" + this.layoutType + ", dataType=" + this.dataType + ", title=" + this.title + ", params=" + this.params + ", resultKey=" + this.resultKey + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ OpenSprintBottomSheet(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? MapsKt.emptyMap() : map, (i10 & 256) != 0 ? "dialogResult" : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenSprintBottomSheet(String layoutUrl, String dataUrl, String str, String str2, String str3, String str4, String str5, Map<String, String> params, String resultKey, String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            this.layoutUrl = layoutUrl;
            this.dataUrl = dataUrl;
            this.layoutUrlTag = str;
            this.dataUrlTag = str2;
            this.layoutType = str3;
            this.dataType = str4;
            this.title = str5;
            this.params = params;
            this.resultKey = resultKey;
            this.condition = str6;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDataType$annotations() {
        }

        public static /* synthetic */ void getDataUrl$annotations() {
        }

        public static /* synthetic */ void getDataUrlTag$annotations() {
        }

        public static /* synthetic */ void getLayoutType$annotations() {
        }

        public static /* synthetic */ void getLayoutUrl$annotations() {
        }

        public static /* synthetic */ void getLayoutUrlTag$annotations() {
        }

        public static /* synthetic */ void getParams$annotations() {
        }

        public static /* synthetic */ void getResultKey$annotations() {
        }

        public static /* synthetic */ void getTitle$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\b\u0010\tBO\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0019R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010+\u001a\u0004\b/\u0010\u001cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\u001c¨\u00065"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "deeplinkUrl", "condition", "", "onSuccess", "onFailure", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeeplinkUrl", "getDeeplinkUrl$annotations", "()V", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnSuccess", "getOnSuccess$annotations", "getOnFailure", "getOnFailure$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSprintDeeplink extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String deeplinkUrl;
        private final List<Action> onFailure;
        private final List<Action> onSuccess;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$OpenSprintDeeplink$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OpenSprintDeeplink(int i10, String str, String str2, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$OpenSprintDeeplink$$serializer.INSTANCE.getDescriptor());
            }
            this.deeplinkUrl = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
            if ((i10 & 4) == 0) {
                this.onSuccess = CollectionsKt.emptyList();
            } else {
                this.onSuccess = list;
            }
            if ((i10 & 8) == 0) {
                this.onFailure = CollectionsKt.emptyList();
            } else {
                this.onFailure = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OpenSprintDeeplink copy$default(OpenSprintDeeplink openSprintDeeplink, String str, String str2, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = openSprintDeeplink.deeplinkUrl;
            }
            if ((i10 & 2) != 0) {
                str2 = openSprintDeeplink.condition;
            }
            if ((i10 & 4) != 0) {
                list = openSprintDeeplink.onSuccess;
            }
            if ((i10 & 8) != 0) {
                list2 = openSprintDeeplink.onFailure;
            }
            return openSprintDeeplink.copy(str, str2, list, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(OpenSprintDeeplink self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.deeplinkUrl);
            if (output.rtsRj(serialDesc, 1) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.onSuccess, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.onSuccess);
            }
            if (!output.rtsRj(serialDesc, 3) && Intrinsics.areEqual(self.onFailure, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 3, aAnYcstArr[3], self.onFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component3() {
            return this.onSuccess;
        }

        public final List<Action> component4() {
            return this.onFailure;
        }

        public final OpenSprintDeeplink copy(String deeplinkUrl, String condition, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            return new OpenSprintDeeplink(deeplinkUrl, condition, onSuccess, onFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenSprintDeeplink)) {
                return false;
            }
            OpenSprintDeeplink openSprintDeeplink = (OpenSprintDeeplink) other;
            return Intrinsics.areEqual(this.deeplinkUrl, openSprintDeeplink.deeplinkUrl) && Intrinsics.areEqual(this.condition, openSprintDeeplink.condition) && Intrinsics.areEqual(this.onSuccess, openSprintDeeplink.onSuccess) && Intrinsics.areEqual(this.onFailure, openSprintDeeplink.onFailure);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        public final List<Action> getOnFailure() {
            return this.onFailure;
        }

        public final List<Action> getOnSuccess() {
            return this.onSuccess;
        }

        public int hashCode() {
            int iHashCode = this.deeplinkUrl.hashCode() * 31;
            String str = this.condition;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onSuccess.hashCode()) * 31) + this.onFailure.hashCode();
        }

        public String toString() {
            return "OpenSprintDeeplink(deeplinkUrl=" + this.deeplinkUrl + ", condition=" + this.condition + ", onSuccess=" + this.onSuccess + ", onFailure=" + this.onFailure + ")";
        }

        public /* synthetic */ OpenSprintDeeplink(String str, String str2, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OpenSprintDeeplink(String deeplinkUrl, String str, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            super(null);
            Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            this.deeplinkUrl = deeplinkUrl;
            this.condition = str;
            this.onSuccess = onSuccess;
            this.onFailure = onFailure;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDeeplinkUrl$annotations() {
        }

        public static /* synthetic */ void getOnFailure$annotations() {
        }

        public static /* synthetic */ void getOnSuccess$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0002LKB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB\u008b\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u008c\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00104\u0012\u0004\b9\u00107\u001a\u0004\b8\u0010\u001fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00104\u0012\u0004\b;\u00107\u001a\u0004\b:\u0010\u001fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00104\u0012\u0004\b=\u00107\u001a\u0004\b<\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b?\u00107\u001a\u0004\b>\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00104\u0012\u0004\bA\u00107\u001a\u0004\b@\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00104\u0012\u0004\bC\u00107\u001a\u0004\bB\u0010\u001fR,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010D\u0012\u0004\bF\u00107\u001a\u0004\bE\u0010'R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00104\u0012\u0004\bH\u00107\u001a\u0004\bG\u0010\u001fR\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u00104\u0012\u0004\bJ\u00107\u001a\u0004\bI\u0010\u001f¨\u0006M"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "layoutUrl", "dataUrl", "layoutUrlTag", "dataUrlTag", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "title", "", "params", "resultKey", "condition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/Map;", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLayoutUrl", "getLayoutUrl$annotations", "()V", "getDataUrl", "getDataUrl$annotations", "getLayoutUrlTag", "getLayoutUrlTag$annotations", "getDataUrlTag", "getDataUrlTag$annotations", "getLayoutType", "getLayoutType$annotations", "getDataType", "getDataType$annotations", "getTitle", "getTitle$annotations", "Ljava/util/Map;", "getParams", "getParams$annotations", "getResultKey", "getResultKey$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSprintDialog extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String dataType;
        private final String dataUrl;
        private final String dataUrlTag;
        private final String layoutType;
        private final String layoutUrl;
        private final String layoutUrlTag;
        private final Map<String, String> params;
        private final String resultKey;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$OpenSprintDialog$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            $childSerializers = new p739yb.AAnYcst[]{null, null, null, null, null, null, null, new QChIE25g(hUwff, hUwff), null, null};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OpenSprintDialog(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$OpenSprintDialog$$serializer.INSTANCE.getDescriptor());
            }
            this.layoutUrl = str;
            this.dataUrl = str2;
            if ((i10 & 4) == 0) {
                this.layoutUrlTag = null;
            } else {
                this.layoutUrlTag = str3;
            }
            if ((i10 & 8) == 0) {
                this.dataUrlTag = null;
            } else {
                this.dataUrlTag = str4;
            }
            if ((i10 & 16) == 0) {
                this.layoutType = null;
            } else {
                this.layoutType = str5;
            }
            if ((i10 & 32) == 0) {
                this.dataType = null;
            } else {
                this.dataType = str6;
            }
            if ((i10 & 64) == 0) {
                this.title = null;
            } else {
                this.title = str7;
            }
            if ((i10 & 128) == 0) {
                this.params = MapsKt.emptyMap();
            } else {
                this.params = map;
            }
            if ((i10 & 256) == 0) {
                this.resultKey = "dialogResult";
            } else {
                this.resultKey = str8;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
                this.condition = null;
            } else {
                this.condition = str9;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OpenSprintDialog copy$default(OpenSprintDialog openSprintDialog, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = openSprintDialog.layoutUrl;
            }
            if ((i10 & 2) != 0) {
                str2 = openSprintDialog.dataUrl;
            }
            if ((i10 & 4) != 0) {
                str3 = openSprintDialog.layoutUrlTag;
            }
            if ((i10 & 8) != 0) {
                str4 = openSprintDialog.dataUrlTag;
            }
            if ((i10 & 16) != 0) {
                str5 = openSprintDialog.layoutType;
            }
            if ((i10 & 32) != 0) {
                str6 = openSprintDialog.dataType;
            }
            if ((i10 & 64) != 0) {
                str7 = openSprintDialog.title;
            }
            if ((i10 & 128) != 0) {
                map = openSprintDialog.params;
            }
            if ((i10 & 256) != 0) {
                str8 = openSprintDialog.resultKey;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str9 = openSprintDialog.condition;
            }
            String str10 = str8;
            String str11 = str9;
            String str12 = str7;
            Map map2 = map;
            String str13 = str5;
            String str14 = str6;
            return openSprintDialog.copy(str, str2, str3, str4, str13, str14, str12, map2, str10, str11);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(OpenSprintDialog self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.layoutUrl);
            output.c1pvtY(serialDesc, 1, self.dataUrl);
            if (output.rtsRj(serialDesc, 2) || self.layoutUrlTag != null) {
                output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.layoutUrlTag);
            }
            if (output.rtsRj(serialDesc, 3) || self.dataUrlTag != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.dataUrlTag);
            }
            if (output.rtsRj(serialDesc, 4) || self.layoutType != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.layoutType);
            }
            if (output.rtsRj(serialDesc, 5) || self.dataType != null) {
                output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.dataType);
            }
            if (output.rtsRj(serialDesc, 6) || self.title != null) {
                output.uTIfLNK0(serialDesc, 6, HUwff.eszJ2B0a, self.title);
            }
            if (output.rtsRj(serialDesc, 7) || !Intrinsics.areEqual(self.params, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 7, aAnYcstArr[7], self.params);
            }
            if (output.rtsRj(serialDesc, 8) || !Intrinsics.areEqual(self.resultKey, "dialogResult")) {
                output.c1pvtY(serialDesc, 8, self.resultKey);
            }
            if (!output.rtsRj(serialDesc, 9) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 9, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLayoutUrl() {
            return this.layoutUrl;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDataUrl() {
            return this.dataUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLayoutUrlTag() {
            return this.layoutUrlTag;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDataUrlTag() {
            return this.dataUrlTag;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLayoutType() {
            return this.layoutType;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDataType() {
            return this.dataType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Map<String, String> component8() {
            return this.params;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getResultKey() {
            return this.resultKey;
        }

        public final OpenSprintDialog copy(String layoutUrl, String dataUrl, String layoutUrlTag, String dataUrlTag, String layoutType, String dataType, String title, Map<String, String> params, String resultKey, String condition) {
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            return new OpenSprintDialog(layoutUrl, dataUrl, layoutUrlTag, dataUrlTag, layoutType, dataType, title, params, resultKey, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenSprintDialog)) {
                return false;
            }
            OpenSprintDialog openSprintDialog = (OpenSprintDialog) other;
            return Intrinsics.areEqual(this.layoutUrl, openSprintDialog.layoutUrl) && Intrinsics.areEqual(this.dataUrl, openSprintDialog.dataUrl) && Intrinsics.areEqual(this.layoutUrlTag, openSprintDialog.layoutUrlTag) && Intrinsics.areEqual(this.dataUrlTag, openSprintDialog.dataUrlTag) && Intrinsics.areEqual(this.layoutType, openSprintDialog.layoutType) && Intrinsics.areEqual(this.dataType, openSprintDialog.dataType) && Intrinsics.areEqual(this.title, openSprintDialog.title) && Intrinsics.areEqual(this.params, openSprintDialog.params) && Intrinsics.areEqual(this.resultKey, openSprintDialog.resultKey) && Intrinsics.areEqual(this.condition, openSprintDialog.condition);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDataType() {
            return this.dataType;
        }

        public final String getDataUrl() {
            return this.dataUrl;
        }

        public final String getDataUrlTag() {
            return this.dataUrlTag;
        }

        public final String getLayoutType() {
            return this.layoutType;
        }

        public final String getLayoutUrl() {
            return this.layoutUrl;
        }

        public final String getLayoutUrlTag() {
            return this.layoutUrlTag;
        }

        public final Map<String, String> getParams() {
            return this.params;
        }

        public final String getResultKey() {
            return this.resultKey;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.layoutUrl.hashCode() * 31) + this.dataUrl.hashCode()) * 31;
            String str = this.layoutUrlTag;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dataUrlTag;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.layoutType;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.dataType;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.title;
            int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.params.hashCode()) * 31) + this.resultKey.hashCode()) * 31;
            String str6 = this.condition;
            return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            return "OpenSprintDialog(layoutUrl=" + this.layoutUrl + ", dataUrl=" + this.dataUrl + ", layoutUrlTag=" + this.layoutUrlTag + ", dataUrlTag=" + this.dataUrlTag + ", layoutType=" + this.layoutType + ", dataType=" + this.dataType + ", title=" + this.title + ", params=" + this.params + ", resultKey=" + this.resultKey + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ OpenSprintDialog(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, String str8, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? MapsKt.emptyMap() : map, (i10 & 256) != 0 ? "dialogResult" : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenSprintDialog(String layoutUrl, String dataUrl, String str, String str2, String str3, String str4, String str5, Map<String, String> params, String resultKey, String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(resultKey, "resultKey");
            this.layoutUrl = layoutUrl;
            this.dataUrl = dataUrl;
            this.layoutUrlTag = str;
            this.dataUrlTag = str2;
            this.layoutType = str3;
            this.dataType = str4;
            this.title = str5;
            this.params = params;
            this.resultKey = resultKey;
            this.condition = str6;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDataType$annotations() {
        }

        public static /* synthetic */ void getDataUrl$annotations() {
        }

        public static /* synthetic */ void getDataUrlTag$annotations() {
        }

        public static /* synthetic */ void getLayoutType$annotations() {
        }

        public static /* synthetic */ void getLayoutUrl$annotations() {
        }

        public static /* synthetic */ void getLayoutUrlTag$annotations() {
        }

        public static /* synthetic */ void getParams$annotations() {
        }

        public static /* synthetic */ void getResultKey$annotations() {
        }

        public static /* synthetic */ void getTitle$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nB[\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR2\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010\u001cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010*\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010\u001a¨\u00068"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "expression", "", "", "cases", "defaultActions", "condition", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getExpression", "getExpression$annotations", "()V", "Ljava/util/Map;", "getCases", "getCases$annotations", "Ljava/util/List;", "getDefaultActions", "getDefaultActions$annotations", "getCondition", "getCondition$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Switch extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final Map<String, List<Action>> cases;
        private final String condition;
        private final List<Action> defaultActions;
        private final String expression;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$Switch$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, new QChIE25g(hUwff, new Cb.N1vNRFSd(companion.serializer())), new Cb.N1vNRFSd(companion.serializer()), null};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Switch(int i10, String str, Map map, List list, String str2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$Switch$$serializer.INSTANCE.getDescriptor());
            }
            this.expression = str;
            if ((i10 & 2) == 0) {
                this.cases = MapsKt.emptyMap();
            } else {
                this.cases = map;
            }
            if ((i10 & 4) == 0) {
                this.defaultActions = CollectionsKt.emptyList();
            } else {
                this.defaultActions = list;
            }
            if ((i10 & 8) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Switch copy$default(Switch r10, String str, Map map, List list, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = r10.expression;
            }
            if ((i10 & 2) != 0) {
                map = r10.cases;
            }
            if ((i10 & 4) != 0) {
                list = r10.defaultActions;
            }
            if ((i10 & 8) != 0) {
                str2 = r10.condition;
            }
            return r10.copy(str, map, list, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Switch self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.expression);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.cases, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.cases);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.defaultActions, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.defaultActions);
            }
            if (!output.rtsRj(serialDesc, 3) && self.condition == null) {
                return;
            }
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.condition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExpression() {
            return this.expression;
        }

        public final Map<String, List<Action>> component2() {
            return this.cases;
        }

        public final List<Action> component3() {
            return this.defaultActions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final Switch copy(String expression, Map<String, ? extends List<? extends Action>> cases, List<? extends Action> defaultActions, String condition) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            Intrinsics.checkNotNullParameter(cases, "cases");
            Intrinsics.checkNotNullParameter(defaultActions, "defaultActions");
            return new Switch(expression, cases, defaultActions, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r10 = (Switch) other;
            return Intrinsics.areEqual(this.expression, r10.expression) && Intrinsics.areEqual(this.cases, r10.cases) && Intrinsics.areEqual(this.defaultActions, r10.defaultActions) && Intrinsics.areEqual(this.condition, r10.condition);
        }

        public final Map<String, List<Action>> getCases() {
            return this.cases;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> getDefaultActions() {
            return this.defaultActions;
        }

        public final String getExpression() {
            return this.expression;
        }

        public int hashCode() {
            int iHashCode = ((((this.expression.hashCode() * 31) + this.cases.hashCode()) * 31) + this.defaultActions.hashCode()) * 31;
            String str = this.condition;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Switch(expression=" + this.expression + ", cases=" + this.cases + ", defaultActions=" + this.defaultActions + ", condition=" + this.condition + ")";
        }

        public /* synthetic */ Switch(String str, Map map, List list, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Switch(String expression, Map<String, ? extends List<? extends Action>> cases, List<? extends Action> defaultActions, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            Intrinsics.checkNotNullParameter(cases, "cases");
            Intrinsics.checkNotNullParameter(defaultActions, "defaultActions");
            this.expression = expression;
            this.cases = cases;
            this.defaultActions = defaultActions;
            this.condition = str;
        }

        public static /* synthetic */ void getCases$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDefaultActions$annotations() {
        }

        public static /* synthetic */ void getExpression$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\b\u0010\tBO\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0019R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010+\u001a\u0004\b/\u0010\u001cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\u001c¨\u00065"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "formId", "condition", "", "onValid", "onInvalid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFormId", "getFormId$annotations", "()V", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnValid", "getOnValid$annotations", "getOnInvalid", "getOnInvalid$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ValidateForm extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String formId;
        private final List<Action> onInvalid;
        private final List<Action> onValid;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$ValidateForm$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ValidateForm(int i10, String str, String str2, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$ValidateForm$$serializer.INSTANCE.getDescriptor());
            }
            this.formId = str;
            if ((i10 & 2) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
            if ((i10 & 4) == 0) {
                this.onValid = CollectionsKt.emptyList();
            } else {
                this.onValid = list;
            }
            if ((i10 & 8) == 0) {
                this.onInvalid = CollectionsKt.emptyList();
            } else {
                this.onInvalid = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValidateForm copy$default(ValidateForm validateForm, String str, String str2, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = validateForm.formId;
            }
            if ((i10 & 2) != 0) {
                str2 = validateForm.condition;
            }
            if ((i10 & 4) != 0) {
                list = validateForm.onValid;
            }
            if ((i10 & 8) != 0) {
                list2 = validateForm.onInvalid;
            }
            return validateForm.copy(str, str2, list, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ValidateForm self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.formId);
            if (output.rtsRj(serialDesc, 1) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.onValid, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.onValid);
            }
            if (!output.rtsRj(serialDesc, 3) && Intrinsics.areEqual(self.onInvalid, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 3, aAnYcstArr[3], self.onInvalid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormId() {
            return this.formId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component3() {
            return this.onValid;
        }

        public final List<Action> component4() {
            return this.onInvalid;
        }

        public final ValidateForm copy(String formId, String condition, List<? extends Action> onValid, List<? extends Action> onInvalid) {
            Intrinsics.checkNotNullParameter(formId, "formId");
            Intrinsics.checkNotNullParameter(onValid, "onValid");
            Intrinsics.checkNotNullParameter(onInvalid, "onInvalid");
            return new ValidateForm(formId, condition, onValid, onInvalid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidateForm)) {
                return false;
            }
            ValidateForm validateForm = (ValidateForm) other;
            return Intrinsics.areEqual(this.formId, validateForm.formId) && Intrinsics.areEqual(this.condition, validateForm.condition) && Intrinsics.areEqual(this.onValid, validateForm.onValid) && Intrinsics.areEqual(this.onInvalid, validateForm.onInvalid);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getFormId() {
            return this.formId;
        }

        public final List<Action> getOnInvalid() {
            return this.onInvalid;
        }

        public final List<Action> getOnValid() {
            return this.onValid;
        }

        public int hashCode() {
            int iHashCode = this.formId.hashCode() * 31;
            String str = this.condition;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onValid.hashCode()) * 31) + this.onInvalid.hashCode();
        }

        public String toString() {
            return "ValidateForm(formId=" + this.formId + ", condition=" + this.condition + ", onValid=" + this.onValid + ", onInvalid=" + this.onInvalid + ")";
        }

        public /* synthetic */ ValidateForm(String str, String str2, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ValidateForm(String formId, String str, List<? extends Action> onValid, List<? extends Action> onInvalid) {
            super(null);
            Intrinsics.checkNotNullParameter(formId, "formId");
            Intrinsics.checkNotNullParameter(onValid, "onValid");
            Intrinsics.checkNotNullParameter(onInvalid, "onInvalid");
            this.formId = formId;
            this.condition = str;
            this.onValid = onValid;
            this.onInvalid = onInvalid;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getFormId$annotations() {
        }

        public static /* synthetic */ void getOnInvalid$annotations() {
        }

        public static /* synthetic */ void getOnValid$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002IHBe\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fBy\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003¢\u0006\u0004\b)\u0010(Jr\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00108\u0012\u0004\b:\u00107\u001a\u0004\b9\u0010!R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010;\u0012\u0004\b=\u00107\u001a\u0004\b<\u0010#R,\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010>\u0012\u0004\b@\u00107\u001a\u0004\b?\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010;\u0012\u0004\bB\u00107\u001a\u0004\bA\u0010#R&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010C\u0012\u0004\bE\u00107\u001a\u0004\bD\u0010(R&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010C\u0012\u0004\bG\u00107\u001a\u0004\bF\u0010(¨\u0006J"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "layout", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "data", "", "title", "", "params", "condition", "", "onSuccess", "onFailure", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "component2", "()Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/util/Map;", "component5", "component6", "()Ljava/util/List;", "component7", "copy", "(Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "getLayout", "getLayout$annotations", "()V", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "getData", "getData$annotations", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "Ljava/util/Map;", "getParams", "getParams$annotations", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnSuccess", "getOnSuccess$annotations", "getOnFailure", "getOnFailure$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSprintUI extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final DataConfig data;
        private final LayoutConfig layout;
        private final List<Action> onFailure;
        private final List<Action> onSuccess;
        private final Map<String, String> params;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$OpenSprintUI$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            QChIE25g qChIE25g = new QChIE25g(hUwff, hUwff);
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, null, qChIE25g, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OpenSprintUI(int i10, LayoutConfig layoutConfig, DataConfig dataConfig, String str, Map map, String str2, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$OpenSprintUI$$serializer.INSTANCE.getDescriptor());
            }
            this.layout = layoutConfig;
            this.data = dataConfig;
            if ((i10 & 4) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i10 & 8) == 0) {
                this.params = MapsKt.emptyMap();
            } else {
                this.params = map;
            }
            if ((i10 & 16) == 0) {
                this.condition = null;
            } else {
                this.condition = str2;
            }
            if ((i10 & 32) == 0) {
                this.onSuccess = CollectionsKt.emptyList();
            } else {
                this.onSuccess = list;
            }
            if ((i10 & 64) == 0) {
                this.onFailure = CollectionsKt.emptyList();
            } else {
                this.onFailure = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OpenSprintUI copy$default(OpenSprintUI openSprintUI, LayoutConfig layoutConfig, DataConfig dataConfig, String str, Map map, String str2, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                layoutConfig = openSprintUI.layout;
            }
            if ((i10 & 2) != 0) {
                dataConfig = openSprintUI.data;
            }
            if ((i10 & 4) != 0) {
                str = openSprintUI.title;
            }
            if ((i10 & 8) != 0) {
                map = openSprintUI.params;
            }
            if ((i10 & 16) != 0) {
                str2 = openSprintUI.condition;
            }
            if ((i10 & 32) != 0) {
                list = openSprintUI.onSuccess;
            }
            if ((i10 & 64) != 0) {
                list2 = openSprintUI.onFailure;
            }
            List list3 = list;
            List list4 = list2;
            String str3 = str2;
            String str4 = str;
            return openSprintUI.copy(layoutConfig, dataConfig, str4, map, str3, list3, list4);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(OpenSprintUI self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.wtGiK9b(serialDesc, 0, LayoutConfig$$serializer.INSTANCE, self.layout);
            output.wtGiK9b(serialDesc, 1, DataConfig$$serializer.INSTANCE, self.data);
            if (output.rtsRj(serialDesc, 2) || self.title != null) {
                output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.title);
            }
            if (output.rtsRj(serialDesc, 3) || !Intrinsics.areEqual(self.params, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 3, aAnYcstArr[3], self.params);
            }
            if (output.rtsRj(serialDesc, 4) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 5) || !Intrinsics.areEqual(self.onSuccess, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.onSuccess);
            }
            if (!output.rtsRj(serialDesc, 6) && Intrinsics.areEqual(self.onFailure, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 6, aAnYcstArr[6], self.onFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LayoutConfig getLayout() {
            return this.layout;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DataConfig getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Map<String, String> component4() {
            return this.params;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component6() {
            return this.onSuccess;
        }

        public final List<Action> component7() {
            return this.onFailure;
        }

        public final OpenSprintUI copy(LayoutConfig layout, DataConfig data, String title, Map<String, String> params, String condition, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            return new OpenSprintUI(layout, data, title, params, condition, onSuccess, onFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenSprintUI)) {
                return false;
            }
            OpenSprintUI openSprintUI = (OpenSprintUI) other;
            return Intrinsics.areEqual(this.layout, openSprintUI.layout) && Intrinsics.areEqual(this.data, openSprintUI.data) && Intrinsics.areEqual(this.title, openSprintUI.title) && Intrinsics.areEqual(this.params, openSprintUI.params) && Intrinsics.areEqual(this.condition, openSprintUI.condition) && Intrinsics.areEqual(this.onSuccess, openSprintUI.onSuccess) && Intrinsics.areEqual(this.onFailure, openSprintUI.onFailure);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final DataConfig getData() {
            return this.data;
        }

        public final LayoutConfig getLayout() {
            return this.layout;
        }

        public final List<Action> getOnFailure() {
            return this.onFailure;
        }

        public final List<Action> getOnSuccess() {
            return this.onSuccess;
        }

        public final Map<String, String> getParams() {
            return this.params;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.layout.hashCode() * 31) + this.data.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.params.hashCode()) * 31;
            String str2 = this.condition;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onSuccess.hashCode()) * 31) + this.onFailure.hashCode();
        }

        public String toString() {
            return "OpenSprintUI(layout=" + this.layout + ", data=" + this.data + ", title=" + this.title + ", params=" + this.params + ", condition=" + this.condition + ", onSuccess=" + this.onSuccess + ", onFailure=" + this.onFailure + ")";
        }

        public /* synthetic */ OpenSprintUI(LayoutConfig layoutConfig, DataConfig dataConfig, String str, Map map, String str2, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(layoutConfig, dataConfig, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? MapsKt.emptyMap() : map, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list, (i10 & 64) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OpenSprintUI(LayoutConfig layout, DataConfig data, String str, Map<String, String> params, String str2, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            super(null);
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            this.layout = layout;
            this.data = data;
            this.title = str;
            this.params = params;
            this.condition = str2;
            this.onSuccess = onSuccess;
            this.onFailure = onFailure;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getData$annotations() {
        }

        public static /* synthetic */ void getLayout$annotations() {
        }

        public static /* synthetic */ void getOnFailure$annotations() {
        }

        public static /* synthetic */ void getOnSuccess$annotations() {
        }

        public static /* synthetic */ void getParams$annotations() {
        }

        public static /* synthetic */ void getTitle$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bBc\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0004\b!\u0010 J\\\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\u001bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010,\u0012\u0004\b1\u0010/\u001a\u0004\b0\u0010\u001bR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010,\u0012\u0004\b3\u0010/\u001a\u0004\b2\u0010\u001bR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010,\u0012\u0004\b5\u0010/\u001a\u0004\b4\u0010\u001bR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00106\u0012\u0004\b8\u0010/\u001a\u0004\b7\u0010 R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00106\u0012\u0004\b:\u0010/\u001a\u0004\b9\u0010 ¨\u0006="}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "formId", "url", "method", "condition", "", "onSuccess", "onFailure", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFormId", "getFormId$annotations", "()V", "getUrl", "getUrl$annotations", "getMethod", "getMethod$annotations", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnSuccess", "getOnSuccess$annotations", "getOnFailure", "getOnFailure$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SubmitForm extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String condition;
        private final String formId;
        private final String method;
        private final List<Action> onFailure;
        private final List<Action> onSuccess;
        private final String url;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$SubmitForm$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SubmitForm(int i10, String str, String str2, String str3, String str4, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$SubmitForm$$serializer.INSTANCE.getDescriptor());
            }
            this.formId = str;
            if ((i10 & 2) == 0) {
                this.url = null;
            } else {
                this.url = str2;
            }
            if ((i10 & 4) == 0) {
                this.method = "POST";
            } else {
                this.method = str3;
            }
            if ((i10 & 8) == 0) {
                this.condition = null;
            } else {
                this.condition = str4;
            }
            if ((i10 & 16) == 0) {
                this.onSuccess = CollectionsKt.emptyList();
            } else {
                this.onSuccess = list;
            }
            if ((i10 & 32) == 0) {
                this.onFailure = CollectionsKt.emptyList();
            } else {
                this.onFailure = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubmitForm copy$default(SubmitForm submitForm, String str, String str2, String str3, String str4, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = submitForm.formId;
            }
            if ((i10 & 2) != 0) {
                str2 = submitForm.url;
            }
            if ((i10 & 4) != 0) {
                str3 = submitForm.method;
            }
            if ((i10 & 8) != 0) {
                str4 = submitForm.condition;
            }
            if ((i10 & 16) != 0) {
                list = submitForm.onSuccess;
            }
            if ((i10 & 32) != 0) {
                list2 = submitForm.onFailure;
            }
            List list3 = list;
            List list4 = list2;
            return submitForm.copy(str, str2, str3, str4, list3, list4);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(SubmitForm self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.formId);
            if (output.rtsRj(serialDesc, 1) || self.url != null) {
                output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.url);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.method, "POST")) {
                output.c1pvtY(serialDesc, 2, self.method);
            }
            if (output.rtsRj(serialDesc, 3) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 4) || !Intrinsics.areEqual(self.onSuccess, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 4, aAnYcstArr[4], self.onSuccess);
            }
            if (!output.rtsRj(serialDesc, 5) && Intrinsics.areEqual(self.onFailure, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.onFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormId() {
            return this.formId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component5() {
            return this.onSuccess;
        }

        public final List<Action> component6() {
            return this.onFailure;
        }

        public final SubmitForm copy(String formId, String url, String method, String condition, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            Intrinsics.checkNotNullParameter(formId, "formId");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            return new SubmitForm(formId, url, method, condition, onSuccess, onFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubmitForm)) {
                return false;
            }
            SubmitForm submitForm = (SubmitForm) other;
            return Intrinsics.areEqual(this.formId, submitForm.formId) && Intrinsics.areEqual(this.url, submitForm.url) && Intrinsics.areEqual(this.method, submitForm.method) && Intrinsics.areEqual(this.condition, submitForm.condition) && Intrinsics.areEqual(this.onSuccess, submitForm.onSuccess) && Intrinsics.areEqual(this.onFailure, submitForm.onFailure);
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getFormId() {
            return this.formId;
        }

        public final String getMethod() {
            return this.method;
        }

        public final List<Action> getOnFailure() {
            return this.onFailure;
        }

        public final List<Action> getOnSuccess() {
            return this.onSuccess;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.formId.hashCode() * 31;
            String str = this.url;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.method.hashCode()) * 31;
            String str2 = this.condition;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onSuccess.hashCode()) * 31) + this.onFailure.hashCode();
        }

        public String toString() {
            return "SubmitForm(formId=" + this.formId + ", url=" + this.url + ", method=" + this.method + ", condition=" + this.condition + ", onSuccess=" + this.onSuccess + ", onFailure=" + this.onFailure + ")";
        }

        public /* synthetic */ SubmitForm(String str, String str2, String str3, String str4, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "POST" : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? CollectionsKt.emptyList() : list, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubmitForm(String formId, String str, String method, String str2, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            super(null);
            Intrinsics.checkNotNullParameter(formId, "formId");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            this.formId = formId;
            this.url = str;
            this.method = method;
            this.condition = str2;
            this.onSuccess = onSuccess;
            this.onFailure = onFailure;
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getFormId$annotations() {
        }

        public static /* synthetic */ void getMethod$annotations() {
        }

        public static /* synthetic */ void getOnFailure$annotations() {
        }

        public static /* synthetic */ void getOnSuccess$annotations() {
        }

        public static /* synthetic */ void getUrl$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002JIBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB\u0083\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010)J|\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00104\u0012\u0004\b9\u00107\u001a\u0004\b8\u0010\u001fR,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010:\u0012\u0004\b<\u00107\u001a\u0004\b;\u0010\"R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b>\u00107\u001a\u0004\b=\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00104\u0012\u0004\b@\u00107\u001a\u0004\b?\u0010\u001fR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010A\u0012\u0004\bC\u00107\u001a\u0004\bB\u0010&R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010A\u0012\u0004\bE\u00107\u001a\u0004\bD\u0010&R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010F\u0012\u0004\bH\u00107\u001a\u0004\bG\u0010)¨\u0006K"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "delegate", "method", "", "args", "storeResultIn", "condition", "", "onSuccess", "onFailure", "Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "delegateScope", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "()Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;)Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDelegate", "getDelegate$annotations", "()V", "getMethod", "getMethod$annotations", "Ljava/util/Map;", "getArgs", "getArgs$annotations", "getStoreResultIn", "getStoreResultIn$annotations", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnSuccess", "getOnSuccess$annotations", "getOnFailure", "getOnFailure$annotations", "Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "getDelegateScope", "getDelegateScope$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CustomSprintAction extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final Map<String, String> args;
        private final String condition;
        private final String delegate;
        private final DelegateScope delegateScope;
        private final String method;
        private final List<Action> onFailure;
        private final List<Action> onSuccess;
        private final String storeResultIn;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$CustomSprintAction$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            QChIE25g qChIE25g = new QChIE25g(hUwff, hUwff);
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, qChIE25g, null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer()), DelegateScope.INSTANCE.serializer()};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CustomSprintAction(int i10, String str, String str2, Map map, String str3, String str4, List list, List list2, DelegateScope delegateScope, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, Action$CustomSprintAction$$serializer.INSTANCE.getDescriptor());
            }
            this.delegate = str;
            this.method = str2;
            if ((i10 & 4) == 0) {
                this.args = MapsKt.emptyMap();
            } else {
                this.args = map;
            }
            if ((i10 & 8) == 0) {
                this.storeResultIn = null;
            } else {
                this.storeResultIn = str3;
            }
            if ((i10 & 16) == 0) {
                this.condition = null;
            } else {
                this.condition = str4;
            }
            if ((i10 & 32) == 0) {
                this.onSuccess = CollectionsKt.emptyList();
            } else {
                this.onSuccess = list;
            }
            if ((i10 & 64) == 0) {
                this.onFailure = CollectionsKt.emptyList();
            } else {
                this.onFailure = list2;
            }
            if ((i10 & 128) == 0) {
                this.delegateScope = DelegateScope.Global;
            } else {
                this.delegateScope = delegateScope;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CustomSprintAction copy$default(CustomSprintAction customSprintAction, String str, String str2, Map map, String str3, String str4, List list, List list2, DelegateScope delegateScope, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = customSprintAction.delegate;
            }
            if ((i10 & 2) != 0) {
                str2 = customSprintAction.method;
            }
            if ((i10 & 4) != 0) {
                map = customSprintAction.args;
            }
            if ((i10 & 8) != 0) {
                str3 = customSprintAction.storeResultIn;
            }
            if ((i10 & 16) != 0) {
                str4 = customSprintAction.condition;
            }
            if ((i10 & 32) != 0) {
                list = customSprintAction.onSuccess;
            }
            if ((i10 & 64) != 0) {
                list2 = customSprintAction.onFailure;
            }
            if ((i10 & 128) != 0) {
                delegateScope = customSprintAction.delegateScope;
            }
            List list3 = list2;
            DelegateScope delegateScope2 = delegateScope;
            String str5 = str4;
            List list4 = list;
            return customSprintAction.copy(str, str2, map, str3, str5, list4, list3, delegateScope2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(CustomSprintAction self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.delegate);
            output.c1pvtY(serialDesc, 1, self.method);
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.args, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.args);
            }
            if (output.rtsRj(serialDesc, 3) || self.storeResultIn != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.storeResultIn);
            }
            if (output.rtsRj(serialDesc, 4) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 5) || !Intrinsics.areEqual(self.onSuccess, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.onSuccess);
            }
            if (output.rtsRj(serialDesc, 6) || !Intrinsics.areEqual(self.onFailure, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 6, aAnYcstArr[6], self.onFailure);
            }
            if (!output.rtsRj(serialDesc, 7) && self.delegateScope == DelegateScope.Global) {
                return;
            }
            output.wtGiK9b(serialDesc, 7, aAnYcstArr[7], self.delegateScope);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDelegate() {
            return this.delegate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        public final Map<String, String> component3() {
            return this.args;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStoreResultIn() {
            return this.storeResultIn;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component6() {
            return this.onSuccess;
        }

        public final List<Action> component7() {
            return this.onFailure;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DelegateScope getDelegateScope() {
            return this.delegateScope;
        }

        public final CustomSprintAction copy(String delegate, String method, Map<String, String> args, String storeResultIn, String condition, List<? extends Action> onSuccess, List<? extends Action> onFailure, DelegateScope delegateScope) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            Intrinsics.checkNotNullParameter(delegateScope, "delegateScope");
            return new CustomSprintAction(delegate, method, args, storeResultIn, condition, onSuccess, onFailure, delegateScope);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomSprintAction)) {
                return false;
            }
            CustomSprintAction customSprintAction = (CustomSprintAction) other;
            return Intrinsics.areEqual(this.delegate, customSprintAction.delegate) && Intrinsics.areEqual(this.method, customSprintAction.method) && Intrinsics.areEqual(this.args, customSprintAction.args) && Intrinsics.areEqual(this.storeResultIn, customSprintAction.storeResultIn) && Intrinsics.areEqual(this.condition, customSprintAction.condition) && Intrinsics.areEqual(this.onSuccess, customSprintAction.onSuccess) && Intrinsics.areEqual(this.onFailure, customSprintAction.onFailure) && this.delegateScope == customSprintAction.delegateScope;
        }

        public final Map<String, String> getArgs() {
            return this.args;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final String getDelegate() {
            return this.delegate;
        }

        public final DelegateScope getDelegateScope() {
            return this.delegateScope;
        }

        public final String getMethod() {
            return this.method;
        }

        public final List<Action> getOnFailure() {
            return this.onFailure;
        }

        public final List<Action> getOnSuccess() {
            return this.onSuccess;
        }

        public final String getStoreResultIn() {
            return this.storeResultIn;
        }

        public int hashCode() {
            int iHashCode = ((((this.delegate.hashCode() * 31) + this.method.hashCode()) * 31) + this.args.hashCode()) * 31;
            String str = this.storeResultIn;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.condition;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onSuccess.hashCode()) * 31) + this.onFailure.hashCode()) * 31) + this.delegateScope.hashCode();
        }

        public String toString() {
            return "CustomSprintAction(delegate=" + this.delegate + ", method=" + this.method + ", args=" + this.args + ", storeResultIn=" + this.storeResultIn + ", condition=" + this.condition + ", onSuccess=" + this.onSuccess + ", onFailure=" + this.onFailure + ", delegateScope=" + this.delegateScope + ")";
        }

        public /* synthetic */ CustomSprintAction(String str, String str2, Map map, String str3, String str4, List list, List list2, DelegateScope delegateScope, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list, (i10 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 128) != 0 ? DelegateScope.Global : delegateScope);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CustomSprintAction(String delegate, String method, Map<String, String> args, String str, String str2, List<? extends Action> onSuccess, List<? extends Action> onFailure, DelegateScope delegateScope) {
            super(null);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            Intrinsics.checkNotNullParameter(delegateScope, "delegateScope");
            this.delegate = delegate;
            this.method = method;
            this.args = args;
            this.storeResultIn = str;
            this.condition = str2;
            this.onSuccess = onSuccess;
            this.onFailure = onFailure;
            this.delegateScope = delegateScope;
        }

        public static /* synthetic */ void getArgs$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getDelegate$annotations() {
        }

        public static /* synthetic */ void getDelegateScope$annotations() {
        }

        public static /* synthetic */ void getMethod$annotations() {
        }

        public static /* synthetic */ void getOnFailure$annotations() {
        }

        public static /* synthetic */ void getOnSuccess$annotations() {
        }

        public static /* synthetic */ void getStoreResultIn$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002CBBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\f\u0010\rBy\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010$Jr\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\tHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u001dR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00100\u0012\u0004\b5\u00103\u001a\u0004\b4\u0010\u001dR,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00106\u0012\u0004\b8\u00103\u001a\u0004\b7\u0010 R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00100\u0012\u0004\b:\u00103\u001a\u0004\b9\u0010\u001dR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00100\u0012\u0004\b<\u00103\u001a\u0004\b;\u0010\u001dR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010=\u0012\u0004\b?\u00103\u001a\u0004\b>\u0010$R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010=\u0012\u0004\bA\u00103\u001a\u0004\b@\u0010$¨\u0006D"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "url", "method", "", "headers", ScanNPayPaymentsConstants.BODY, "condition", "", "onSuccess", "onFailure", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "()V", "getMethod", "getMethod$annotations", "Ljava/util/Map;", "getHeaders", "getHeaders$annotations", "getBody", "getBody$annotations", "getCondition", "getCondition$annotations", "Ljava/util/List;", "getOnSuccess", "getOnSuccess$annotations", "getOnFailure", "getOnFailure$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HttpRequest extends Action {
        private static final p739yb.AAnYcst[] $childSerializers;
        private final String body;
        private final String condition;
        private final Map<String, String> headers;
        private final String method;
        private final List<Action> onFailure;
        private final List<Action> onSuccess;
        private final String url;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return Action$HttpRequest$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            HUwff hUwff = HUwff.eszJ2B0a;
            QChIE25g qChIE25g = new QChIE25g(hUwff, hUwff);
            Companion companion = Action.INSTANCE;
            $childSerializers = new p739yb.AAnYcst[]{null, null, qChIE25g, null, null, new Cb.N1vNRFSd(companion.serializer()), new Cb.N1vNRFSd(companion.serializer())};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HttpRequest(int i10, String str, String str2, Map map, String str3, String str4, List list, List list2, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (1 != (i10 & 1)) {
                Q5YIo.eszJ2B0a(i10, 1, Action$HttpRequest$$serializer.INSTANCE.getDescriptor());
            }
            this.url = str;
            if ((i10 & 2) == 0) {
                this.method = "GET";
            } else {
                this.method = str2;
            }
            if ((i10 & 4) == 0) {
                this.headers = MapsKt.emptyMap();
            } else {
                this.headers = map;
            }
            if ((i10 & 8) == 0) {
                this.body = null;
            } else {
                this.body = str3;
            }
            if ((i10 & 16) == 0) {
                this.condition = null;
            } else {
                this.condition = str4;
            }
            if ((i10 & 32) == 0) {
                this.onSuccess = CollectionsKt.emptyList();
            } else {
                this.onSuccess = list;
            }
            if ((i10 & 64) == 0) {
                this.onFailure = CollectionsKt.emptyList();
            } else {
                this.onFailure = list2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpRequest copy$default(HttpRequest httpRequest, String str, String str2, Map map, String str3, String str4, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = httpRequest.url;
            }
            if ((i10 & 2) != 0) {
                str2 = httpRequest.method;
            }
            if ((i10 & 4) != 0) {
                map = httpRequest.headers;
            }
            if ((i10 & 8) != 0) {
                str3 = httpRequest.body;
            }
            if ((i10 & 16) != 0) {
                str4 = httpRequest.condition;
            }
            if ((i10 & 32) != 0) {
                list = httpRequest.onSuccess;
            }
            if ((i10 & 64) != 0) {
                list2 = httpRequest.onFailure;
            }
            List list3 = list;
            List list4 = list2;
            String str5 = str4;
            Map map2 = map;
            return httpRequest.copy(str, str2, map2, str3, str5, list3, list4);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(HttpRequest self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            Action.write$Self(self, output, serialDesc);
            p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
            output.c1pvtY(serialDesc, 0, self.url);
            if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.method, "GET")) {
                output.c1pvtY(serialDesc, 1, self.method);
            }
            if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.headers, MapsKt.emptyMap())) {
                output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.headers);
            }
            if (output.rtsRj(serialDesc, 3) || self.body != null) {
                output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.body);
            }
            if (output.rtsRj(serialDesc, 4) || self.condition != null) {
                output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.condition);
            }
            if (output.rtsRj(serialDesc, 5) || !Intrinsics.areEqual(self.onSuccess, CollectionsKt.emptyList())) {
                output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.onSuccess);
            }
            if (!output.rtsRj(serialDesc, 6) && Intrinsics.areEqual(self.onFailure, CollectionsKt.emptyList())) {
                return;
            }
            output.wtGiK9b(serialDesc, 6, aAnYcstArr[6], self.onFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        public final Map<String, String> component3() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        public final List<Action> component6() {
            return this.onSuccess;
        }

        public final List<Action> component7() {
            return this.onFailure;
        }

        public final HttpRequest copy(String url, String method, Map<String, String> headers, String body, String condition, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            return new HttpRequest(url, method, headers, body, condition, onSuccess, onFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HttpRequest)) {
                return false;
            }
            HttpRequest httpRequest = (HttpRequest) other;
            return Intrinsics.areEqual(this.url, httpRequest.url) && Intrinsics.areEqual(this.method, httpRequest.method) && Intrinsics.areEqual(this.headers, httpRequest.headers) && Intrinsics.areEqual(this.body, httpRequest.body) && Intrinsics.areEqual(this.condition, httpRequest.condition) && Intrinsics.areEqual(this.onSuccess, httpRequest.onSuccess) && Intrinsics.areEqual(this.onFailure, httpRequest.onFailure);
        }

        public final String getBody() {
            return this.body;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getMethod() {
            return this.method;
        }

        public final List<Action> getOnFailure() {
            return this.onFailure;
        }

        public final List<Action> getOnSuccess() {
            return this.onSuccess;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = ((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31;
            String str = this.body;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.condition;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onSuccess.hashCode()) * 31) + this.onFailure.hashCode();
        }

        public String toString() {
            return "HttpRequest(url=" + this.url + ", method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", condition=" + this.condition + ", onSuccess=" + this.onSuccess + ", onFailure=" + this.onFailure + ")";
        }

        public /* synthetic */ HttpRequest(String str, String str2, Map map, String str3, String str4, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? "GET" : str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map, (i10 & 8) != 0 ? null : str3, (i10 & 16) == 0 ? str4 : null, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list, (i10 & 64) != 0 ? CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HttpRequest(String url, String method, Map<String, String> headers, String str, String str2, List<? extends Action> onSuccess, List<? extends Action> onFailure) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            this.url = url;
            this.method = method;
            this.headers = headers;
            this.body = str;
            this.condition = str2;
            this.onSuccess = onSuccess;
            this.onFailure = onFailure;
        }

        public static /* synthetic */ void getBody$annotations() {
        }

        public static /* synthetic */ void getCondition$annotations() {
        }

        public static /* synthetic */ void getHeaders$annotations() {
        }

        public static /* synthetic */ void getMethod$annotations() {
        }

        public static /* synthetic */ void getOnFailure$annotations() {
        }

        public static /* synthetic */ void getOnSuccess$annotations() {
        }

        public static /* synthetic */ void getUrl$annotations() {
        }
    }

    public static /* synthetic */ void getFromCaller$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(Action self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
    }
}
