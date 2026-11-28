package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;
import p104db.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003Jo\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\bHÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0011\u0010#\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0018R\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016¨\u00067"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanProgress;", "", "cycleId", "", "overall", "", "results", "", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/RuleTiming;", "safeCount", "unsafeCount", "errorCount", "startedAtMs", "completedAtMs", "awakeDurationMs", "(JLjava/lang/String;Ljava/util/Map;IIIJJJ)V", "getAwakeDurationMs", "()J", "getCompletedAtMs", "getCycleId", "getErrorCount", "()I", "getOverall", "()Ljava/lang/String;", "getResults", "()Ljava/util/Map;", "ruleDurations", "getRuleDurations", "ruleIds", "", "getRuleIds", "()Ljava/util/Set;", "getSafeCount", "getStartedAtMs", "summary", "getSummary", "totalDurationMs", "getTotalDurationMs", "getUnsafeCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ScanProgress {
    private final long awakeDurationMs;
    private final long completedAtMs;
    private final long cycleId;
    private final int errorCount;
    private final String overall;
    private final Map<Integer, RuleTiming> results;
    private final int safeCount;
    private final long startedAtMs;
    private final int unsafeCount;

    public ScanProgress(long j10, String overall, Map<Integer, RuleTiming> results, int i10, int i11, int i12, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(overall, "overall");
        Intrinsics.checkNotNullParameter(results, "results");
        this.cycleId = j10;
        this.overall = overall;
        this.results = results;
        this.safeCount = i10;
        this.unsafeCount = i11;
        this.errorCount = i12;
        this.startedAtMs = j11;
        this.completedAtMs = j12;
        this.awakeDurationMs = j13;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCycleId() {
        return this.cycleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOverall() {
        return this.overall;
    }

    public final Map<Integer, RuleTiming> component3() {
        return this.results;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSafeCount() {
        return this.safeCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUnsafeCount() {
        return this.unsafeCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getErrorCount() {
        return this.errorCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCompletedAtMs() {
        return this.completedAtMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getAwakeDurationMs() {
        return this.awakeDurationMs;
    }

    public final ScanProgress copy(long cycleId, String overall, Map<Integer, RuleTiming> results, int safeCount, int unsafeCount, int errorCount, long startedAtMs, long completedAtMs, long awakeDurationMs) {
        Intrinsics.checkNotNullParameter(overall, "overall");
        Intrinsics.checkNotNullParameter(results, "results");
        return new ScanProgress(cycleId, overall, results, safeCount, unsafeCount, errorCount, startedAtMs, completedAtMs, awakeDurationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanProgress)) {
            return false;
        }
        ScanProgress scanProgress = (ScanProgress) other;
        return this.cycleId == scanProgress.cycleId && Intrinsics.areEqual(this.overall, scanProgress.overall) && Intrinsics.areEqual(this.results, scanProgress.results) && this.safeCount == scanProgress.safeCount && this.unsafeCount == scanProgress.unsafeCount && this.errorCount == scanProgress.errorCount && this.startedAtMs == scanProgress.startedAtMs && this.completedAtMs == scanProgress.completedAtMs && this.awakeDurationMs == scanProgress.awakeDurationMs;
    }

    public final long getAwakeDurationMs() {
        return this.awakeDurationMs;
    }

    public final long getCompletedAtMs() {
        return this.completedAtMs;
    }

    public final long getCycleId() {
        return this.cycleId;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final String getOverall() {
        return this.overall;
    }

    public final Map<Integer, RuleTiming> getResults() {
        return this.results;
    }

    public final Map<Integer, Long> getRuleDurations() {
        Map<Integer, RuleTiming> map = this.results;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), Long.valueOf(((RuleTiming) entry.getValue()).getDurationFromStartMs()));
        }
        return linkedHashMap;
    }

    public final Set<Integer> getRuleIds() {
        return this.results.keySet();
    }

    public final int getSafeCount() {
        return this.safeCount;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final String getSummary() {
        return this.overall + " total=" + getTotalDurationMs() + "ms " + CollectionsKt.joinToString$default(getRuleDurations().entrySet(), null, "[", "]", 0, null, new Function1<Map.Entry<? extends Integer, ? extends Long>, CharSequence>() { // from class: ai.protectt.app.security.shouldnotobfuscated.dto.ScanProgress$summary$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final CharSequence invoke2(Map.Entry<Integer, Long> it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return it2.getKey() + SFMiYa.COLON + it2.getValue();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends Integer, ? extends Long> entry) {
                return invoke2((Map.Entry<Integer, Long>) entry);
            }
        }, 25, null);
    }

    public final long getTotalDurationMs() {
        long j10 = this.awakeDurationMs;
        return j10 >= 0 ? j10 : this.completedAtMs - this.startedAtMs;
    }

    public final int getUnsafeCount() {
        return this.unsafeCount;
    }

    public int hashCode() {
        return Long.hashCode(this.awakeDurationMs) + ((Long.hashCode(this.completedAtMs) + ((Long.hashCode(this.startedAtMs) + Gyx10a.eszJ2B0a(this.errorCount, Gyx10a.eszJ2B0a(this.unsafeCount, Gyx10a.eszJ2B0a(this.safeCount, (this.results.hashCode() + YEvqLi.ihueSqAL(this.overall, Long.hashCode(this.cycleId) * 31, 31)) * 31, 31), 31), 31)) * 31)) * 31);
    }

    public String toString() {
        return "ScanProgress(cycleId=" + this.cycleId + ", overall=" + this.overall + ", results=" + this.results + ", safeCount=" + this.safeCount + ", unsafeCount=" + this.unsafeCount + ", errorCount=" + this.errorCount + ", startedAtMs=" + this.startedAtMs + ", completedAtMs=" + this.completedAtMs + ", awakeDurationMs=" + this.awakeDurationMs + ")";
    }

    public /* synthetic */ ScanProgress(long j10, String str, Map map, int i10, int i11, int i12, long j11, long j12, long j13, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, map, i10, i11, i12, j11, j12, (i13 & 256) != 0 ? -1L : j13);
    }
}
