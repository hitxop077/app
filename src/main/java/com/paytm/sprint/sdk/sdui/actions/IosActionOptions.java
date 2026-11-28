package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003()'B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0015R\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "", "", "dismissal", "<init>", "(Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDismissal", "getDismissal$annotations", "()V", "Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Dismissal;", "getMode", "()Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Dismissal;", "mode", "Companion", "Dismissal", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IosActionOptions {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String dismissal;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return IosActionOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Dismissal;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "AUTO", "POP", "DISMISS", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Dismissal {
        AUTO("auto"),
        POP("pop"),
        DISMISS("dismiss");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Dismissal$Companion;", "", "<init>", "()V", "fromWire", "Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions$Dismissal;", "value", "", "isKnown", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Dismissal fromWire(String value) {
                Dismissal next;
                Iterator<Dismissal> it2 = Dismissal.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!StringsKt.equals(next.getWire(), value, true));
                Dismissal dismissal = next;
                return dismissal == null ? Dismissal.AUTO : dismissal;
            }

            public final boolean isKnown(String value) {
                if (value != null) {
                    EnumEntries<Dismissal> entries = Dismissal.getEntries();
                    if (entries != null && entries.isEmpty()) {
                        return false;
                    }
                    Iterator<Dismissal> it2 = entries.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.equals(it2.next().getWire(), value, true)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            private Companion() {
            }
        }

        Dismissal(String str) {
            this.wire = str;
        }

        public static EnumEntries<Dismissal> getEntries() {
            return $ENTRIES;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    public IosActionOptions() {
        this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ IosActionOptions copy$default(IosActionOptions iosActionOptions, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iosActionOptions.dismissal;
        }
        return iosActionOptions.copy(str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(IosActionOptions self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (!output.rtsRj(serialDesc, 0) && self.dismissal == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.dismissal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDismissal() {
        return this.dismissal;
    }

    public final IosActionOptions copy(String dismissal) {
        return new IosActionOptions(dismissal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IosActionOptions) && Intrinsics.areEqual(this.dismissal, ((IosActionOptions) other).dismissal);
    }

    public final String getDismissal() {
        return this.dismissal;
    }

    public final Dismissal getMode() {
        return Dismissal.INSTANCE.fromWire(this.dismissal);
    }

    public int hashCode() {
        String str = this.dismissal;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "IosActionOptions(dismissal=" + this.dismissal + ")";
    }

    public /* synthetic */ IosActionOptions(int i10, String str, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.dismissal = null;
        } else {
            this.dismissal = str;
        }
    }

    public IosActionOptions(String str) {
        this.dismissal = str;
    }

    public /* synthetic */ IosActionOptions(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ void getDismissal$annotations() {
    }
}
