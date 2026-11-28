package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/debug/StateTabRow;", "", "key", "", "displayKey", "group", "preview", "typeTag", "changed", "", "divergent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getKey", "()Ljava/lang/String;", "getDisplayKey", "getGroup", "getPreview", "getTypeTag", "getChanged", "()Z", "getDivergent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StateTabRow {
    public static final int $stable = 0;
    private final boolean changed;
    private final String displayKey;
    private final boolean divergent;
    private final String group;
    private final String key;
    private final String preview;
    private final String typeTag;

    public StateTabRow(String key, String displayKey, String group, String preview, String str, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(displayKey, "displayKey");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.key = key;
        this.displayKey = displayKey;
        this.group = group;
        this.preview = preview;
        this.typeTag = str;
        this.changed = z10;
        this.divergent = z11;
    }

    public static /* synthetic */ StateTabRow copy$default(StateTabRow stateTabRow, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = stateTabRow.key;
        }
        if ((i10 & 2) != 0) {
            str2 = stateTabRow.displayKey;
        }
        if ((i10 & 4) != 0) {
            str3 = stateTabRow.group;
        }
        if ((i10 & 8) != 0) {
            str4 = stateTabRow.preview;
        }
        if ((i10 & 16) != 0) {
            str5 = stateTabRow.typeTag;
        }
        if ((i10 & 32) != 0) {
            z10 = stateTabRow.changed;
        }
        if ((i10 & 64) != 0) {
            z11 = stateTabRow.divergent;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        String str6 = str5;
        String str7 = str3;
        return stateTabRow.copy(str, str2, str7, str4, str6, z12, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayKey() {
        return this.displayKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTypeTag() {
        return this.typeTag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getChanged() {
        return this.changed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDivergent() {
        return this.divergent;
    }

    public final StateTabRow copy(String key, String displayKey, String group, String preview, String typeTag, boolean changed, boolean divergent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(displayKey, "displayKey");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new StateTabRow(key, displayKey, group, preview, typeTag, changed, divergent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateTabRow)) {
            return false;
        }
        StateTabRow stateTabRow = (StateTabRow) other;
        return Intrinsics.areEqual(this.key, stateTabRow.key) && Intrinsics.areEqual(this.displayKey, stateTabRow.displayKey) && Intrinsics.areEqual(this.group, stateTabRow.group) && Intrinsics.areEqual(this.preview, stateTabRow.preview) && Intrinsics.areEqual(this.typeTag, stateTabRow.typeTag) && this.changed == stateTabRow.changed && this.divergent == stateTabRow.divergent;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    public final String getDisplayKey() {
        return this.displayKey;
    }

    public final boolean getDivergent() {
        return this.divergent;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getTypeTag() {
        return this.typeTag;
    }

    public int hashCode() {
        int iHashCode = ((((((this.key.hashCode() * 31) + this.displayKey.hashCode()) * 31) + this.group.hashCode()) * 31) + this.preview.hashCode()) * 31;
        String str = this.typeTag;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.changed)) * 31) + Boolean.hashCode(this.divergent);
    }

    public String toString() {
        return "StateTabRow(key=" + this.key + ", displayKey=" + this.displayKey + ", group=" + this.group + ", preview=" + this.preview + ", typeTag=" + this.typeTag + ", changed=" + this.changed + ", divergent=" + this.divergent + ")";
    }
}
