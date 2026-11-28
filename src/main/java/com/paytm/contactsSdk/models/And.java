package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/paytm/contactsSdk/models/And;", "", "Col_0", "", "Col_1", "Col_2", "Col_3", "(JJJJ)V", "getCol_0", "()J", "getCol_1", "getCol_2", "getCol_3", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class And {
    private final long Col_0;
    private final long Col_1;
    private final long Col_2;
    private final long Col_3;

    public And() {
        this(0L, 0L, 0L, 0L, 15, null);
    }

    public static /* synthetic */ And copy$default(And and, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = and.Col_0;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = and.Col_1;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = and.Col_2;
        }
        return and.copy(j14, j15, j12, (i10 & 8) != 0 ? and.Col_3 : j13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCol_0() {
        return this.Col_0;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCol_1() {
        return this.Col_1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCol_2() {
        return this.Col_2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCol_3() {
        return this.Col_3;
    }

    public final And copy(long Col_0, long Col_1, long Col_2, long Col_3) {
        return new And(Col_0, Col_1, Col_2, Col_3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof And)) {
            return false;
        }
        And and = (And) other;
        return this.Col_0 == and.Col_0 && this.Col_1 == and.Col_1 && this.Col_2 == and.Col_2 && this.Col_3 == and.Col_3;
    }

    public final long getCol_0() {
        return this.Col_0;
    }

    public final long getCol_1() {
        return this.Col_1;
    }

    public final long getCol_2() {
        return this.Col_2;
    }

    public final long getCol_3() {
        return this.Col_3;
    }

    public int hashCode() {
        return Long.hashCode(this.Col_3) + ((Long.hashCode(this.Col_2) + ((Long.hashCode(this.Col_1) + (Long.hashCode(this.Col_0) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "And(Col_0=" + this.Col_0 + ", Col_1=" + this.Col_1 + ", Col_2=" + this.Col_2 + ", Col_3=" + this.Col_3 + ")";
    }

    public And(long j10, long j11, long j12, long j13) {
        this.Col_0 = j10;
        this.Col_1 = j11;
        this.Col_2 = j12;
        this.Col_3 = j13;
    }

    public /* synthetic */ And(long j10, long j11, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? 0L : j12, (i10 & 8) != 0 ? 0L : j13);
    }
}
