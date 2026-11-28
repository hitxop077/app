package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GMtmhHQ {
    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;

    public GMtmhHQ(kotlinx.coroutines.flow.HicDZW messagesAsPagingFlow) {
        Intrinsics.checkNotNullParameter(messagesAsPagingFlow, "messagesAsPagingFlow");
        this.eszJ2B0a = messagesAsPagingFlow;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GMtmhHQ) && Intrinsics.areEqual(this.eszJ2B0a, ((GMtmhHQ) obj).eszJ2B0a);
    }

    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "UIPagingData(messagesAsPagingFlow=" + this.eszJ2B0a + ")";
    }

    public /* synthetic */ GMtmhHQ(kotlinx.coroutines.flow.HicDZW hicDZW, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? kotlinx.coroutines.flow.Lx1jI.sMxPLer() : hicDZW);
    }
}
