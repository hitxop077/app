package com.paytm.sprint.sdk.debug;

import Ac.RFQ3AA8;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 =2\u00020\u0001:\u0006>?@AB=B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000f¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R0\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020,`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\"0\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u00103\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\t058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\t088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006C"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer;", "", "", "outlierRatePerSec", "maxComponents", "<init>", "(II)V", "", "id", "", "nowMs", "", "recordRecomposition", "(Ljava/lang/String;J)V", "limit", "", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$ComponentRenders;", "snapshotComponents", "(JI)Ljava/util/List;", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent;", GAUtil.EVENT, "recordSection", "(Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent;)V", WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID, RFQ3AA8.GTM_KEY_PDP_OFFER_REMOVED, CJRConstants.TAB_ADDED, "recordSlotRekey", "(Ljava/lang/String;IIJ)V", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "entry", "setSheetGeometry", "(Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;)V", "snapshotSections", "()Ljava/util/List;", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SlotRekey;", "snapshotSlotRekeys", "snapshotSheetGeometry", "()Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "clear", "()V", "I", "getOutlierRatePerSec", "()I", "Ljava/util/LinkedHashMap;", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$Counter;", "Lkotlin/collections/LinkedHashMap;", "counters", "Ljava/util/LinkedHashMap;", "sectionEvents", "Ljava/util/List;", "slotRekeys", "_sheetGeometry", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "Companion", "Counter", "SheetGeometryEntry", "SectionEvent", "SlotRekey", "ComponentRenders", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderTraceBuffer {
    public static final int MAX_COMPONENTS = 300;
    public static final int MAX_ROWS = 15;
    public static final int OUTLIER_RATE_PER_SEC = 30;
    public static final String OVERFLOW_ID = "(other components)";
    public static final long RATE_WINDOW_MS = 1000;
    public static final int REKEY_CAPACITY = 20;
    public static final int SECTION_CAPACITY = 40;
    private volatile SheetGeometryEntry _sheetGeometry;
    private final ItX6BnZf _version;
    private final LinkedHashMap<String, Counter> counters;
    private final int maxComponents;
    private final int outlierRatePerSec;
    private volatile List<SectionEvent> sectionEvents;
    private volatile List<SlotRekey> slotRekeys;
    private final CWlPQz9u version;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$ComponentRenders;", "", "id", "", "total", "", "ratePerSec", "outlier", "", "<init>", "(Ljava/lang/String;IIZ)V", "getId", "()Ljava/lang/String;", "getTotal", "()I", "getRatePerSec", "getOutlier", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ComponentRenders {
        public static final int $stable = 0;
        private final String id;
        private final boolean outlier;
        private final int ratePerSec;
        private final int total;

        public ComponentRenders(String id2, int i10, int i11, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.id = id2;
            this.total = i10;
            this.ratePerSec = i11;
            this.outlier = z10;
        }

        public static /* synthetic */ ComponentRenders copy$default(ComponentRenders componentRenders, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = componentRenders.id;
            }
            if ((i12 & 2) != 0) {
                i10 = componentRenders.total;
            }
            if ((i12 & 4) != 0) {
                i11 = componentRenders.ratePerSec;
            }
            if ((i12 & 8) != 0) {
                z10 = componentRenders.outlier;
            }
            return componentRenders.copy(str, i10, i11, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRatePerSec() {
            return this.ratePerSec;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getOutlier() {
            return this.outlier;
        }

        public final ComponentRenders copy(String id2, int total, int ratePerSec, boolean outlier) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new ComponentRenders(id2, total, ratePerSec, outlier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComponentRenders)) {
                return false;
            }
            ComponentRenders componentRenders = (ComponentRenders) other;
            return Intrinsics.areEqual(this.id, componentRenders.id) && this.total == componentRenders.total && this.ratePerSec == componentRenders.ratePerSec && this.outlier == componentRenders.outlier;
        }

        public final String getId() {
            return this.id;
        }

        public final boolean getOutlier() {
            return this.outlier;
        }

        public final int getRatePerSec() {
            return this.ratePerSec;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.ratePerSec)) * 31) + Boolean.hashCode(this.outlier);
        }

        public String toString() {
            return "ComponentRenders(id=" + this.id + ", total=" + this.total + ", ratePerSec=" + this.ratePerSec + ", outlier=" + this.outlier + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$Counter;", "", "total", "", "windowStartMs", "", "windowCount", "ratePerSec", "lastMs", "<init>", "(IJIIJ)V", "getTotal", "()I", "setTotal", "(I)V", "getWindowStartMs", "()J", "setWindowStartMs", "(J)V", "getWindowCount", "setWindowCount", "getRatePerSec", "setRatePerSec", "getLastMs", "setLastMs", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Counter {
        private long lastMs;
        private int ratePerSec;
        private int total;
        private int windowCount;
        private long windowStartMs;

        public Counter() {
            this(0, 0L, 0, 0, 0L, 31, null);
        }

        public final long getLastMs() {
            return this.lastMs;
        }

        public final int getRatePerSec() {
            return this.ratePerSec;
        }

        public final int getTotal() {
            return this.total;
        }

        public final int getWindowCount() {
            return this.windowCount;
        }

        public final long getWindowStartMs() {
            return this.windowStartMs;
        }

        public final void setLastMs(long j10) {
            this.lastMs = j10;
        }

        public final void setRatePerSec(int i10) {
            this.ratePerSec = i10;
        }

        public final void setTotal(int i10) {
            this.total = i10;
        }

        public final void setWindowCount(int i10) {
            this.windowCount = i10;
        }

        public final void setWindowStartMs(long j10) {
            this.windowStartMs = j10;
        }

        public Counter(int i10, long j10, int i11, int i12, long j11) {
            this.total = i10;
            this.windowStartMs = j10;
            this.windowCount = i11;
            this.ratePerSec = i12;
            this.lastMs = j11;
        }

        public /* synthetic */ Counter(int i10, long j10, int i11, int i12, long j11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0L : j10, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12, (i13 & 16) != 0 ? 0L : j11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JX\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent;", "", WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID, "", "kind", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent$Kind;", "section", "rowIndex", "", "offsetPx", "publishedTo", "timestampMs", "", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent$Kind;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;J)V", "getListId", "()Ljava/lang/String;", "getKind", "()Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent$Kind;", "getSection", "getRowIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOffsetPx", "()I", "getPublishedTo", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent$Kind;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;J)Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Kind", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SectionEvent {
        public static final int $stable = 0;
        private final Kind kind;
        private final String listId;
        private final int offsetPx;
        private final String publishedTo;
        private final Integer rowIndex;
        private final String section;
        private final long timestampMs;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent$Kind;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "SECTION_CHANGE", "STICKY_PINNED", "STICKY_UNPINNED", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum Kind {
            SECTION_CHANGE("section"),
            STICKY_PINNED("pinned"),
            STICKY_UNPINNED("unpinned");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String label;

            Kind(String str) {
                this.label = str;
            }

            public static EnumEntries<Kind> getEntries() {
                return $ENTRIES;
            }

            public final String getLabel() {
                return this.label;
            }
        }

        public SectionEvent(String listId, Kind kind, String section, Integer num, int i10, String str, long j10) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(section, "section");
            this.listId = listId;
            this.kind = kind;
            this.section = section;
            this.rowIndex = num;
            this.offsetPx = i10;
            this.publishedTo = str;
            this.timestampMs = j10;
        }

        public static /* synthetic */ SectionEvent copy$default(SectionEvent sectionEvent, String str, Kind kind, String str2, Integer num, int i10, String str3, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = sectionEvent.listId;
            }
            if ((i11 & 2) != 0) {
                kind = sectionEvent.kind;
            }
            if ((i11 & 4) != 0) {
                str2 = sectionEvent.section;
            }
            if ((i11 & 8) != 0) {
                num = sectionEvent.rowIndex;
            }
            if ((i11 & 16) != 0) {
                i10 = sectionEvent.offsetPx;
            }
            if ((i11 & 32) != 0) {
                str3 = sectionEvent.publishedTo;
            }
            if ((i11 & 64) != 0) {
                j10 = sectionEvent.timestampMs;
            }
            long j11 = j10;
            int i12 = i10;
            String str4 = str3;
            return sectionEvent.copy(str, kind, str2, num, i12, str4, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getListId() {
            return this.listId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSection() {
            return this.section;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getRowIndex() {
            return this.rowIndex;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getOffsetPx() {
            return this.offsetPx;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPublishedTo() {
            return this.publishedTo;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final SectionEvent copy(String listId, Kind kind, String section, Integer rowIndex, int offsetPx, String publishedTo, long timestampMs) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(section, "section");
            return new SectionEvent(listId, kind, section, rowIndex, offsetPx, publishedTo, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionEvent)) {
                return false;
            }
            SectionEvent sectionEvent = (SectionEvent) other;
            return Intrinsics.areEqual(this.listId, sectionEvent.listId) && this.kind == sectionEvent.kind && Intrinsics.areEqual(this.section, sectionEvent.section) && Intrinsics.areEqual(this.rowIndex, sectionEvent.rowIndex) && this.offsetPx == sectionEvent.offsetPx && Intrinsics.areEqual(this.publishedTo, sectionEvent.publishedTo) && this.timestampMs == sectionEvent.timestampMs;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getListId() {
            return this.listId;
        }

        public final int getOffsetPx() {
            return this.offsetPx;
        }

        public final String getPublishedTo() {
            return this.publishedTo;
        }

        public final Integer getRowIndex() {
            return this.rowIndex;
        }

        public final String getSection() {
            return this.section;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            int iHashCode = ((((this.listId.hashCode() * 31) + this.kind.hashCode()) * 31) + this.section.hashCode()) * 31;
            Integer num = this.rowIndex;
            int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.offsetPx)) * 31;
            String str = this.publishedTo;
            return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "SectionEvent(listId=" + this.listId + ", kind=" + this.kind + ", section=" + this.section + ", rowIndex=" + this.rowIndex + ", offsetPx=" + this.offsetPx + ", publishedTo=" + this.publishedTo + ", timestampMs=" + this.timestampMs + ")";
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RenderTraceBuffer() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    public static /* synthetic */ List snapshotComponents$default(RenderTraceBuffer renderTraceBuffer, long j10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 15;
        }
        return renderTraceBuffer.snapshotComponents(j10, i10);
    }

    public final void clear() {
        if (this.counters.isEmpty() && this.sectionEvents.isEmpty() && this.slotRekeys.isEmpty() && this._sheetGeometry == null) {
            return;
        }
        this.counters.clear();
        this.sectionEvents = CollectionsKt.emptyList();
        this.slotRekeys = CollectionsKt.emptyList();
        this._sheetGeometry = null;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getOutlierRatePerSec() {
        return this.outlierRatePerSec;
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final void recordRecomposition(String id2, long nowMs) {
        long j10;
        boolean z10;
        Intrinsics.checkNotNullParameter(id2, "id");
        if (!this.counters.containsKey(id2) && this.counters.size() >= this.maxComponents) {
            id2 = OVERFLOW_ID;
        }
        LinkedHashMap<String, Counter> linkedHashMap = this.counters;
        Counter counter = linkedHashMap.get(id2);
        if (counter == null) {
            j10 = nowMs;
            counter = new Counter(0, j10, 0, 0, 0L, 29, null);
            linkedHashMap.put(id2, counter);
            z10 = true;
        } else {
            j10 = nowMs;
            z10 = false;
        }
        Counter counter2 = counter;
        counter2.setTotal(counter2.getTotal() + 1);
        long windowStartMs = j10 - counter2.getWindowStartMs();
        if (windowStartMs >= 1000) {
            counter2.setRatePerSec((int) ((((long) counter2.getWindowCount()) * 1000) / windowStartMs));
            counter2.setWindowStartMs(j10);
            counter2.setWindowCount(0);
        }
        counter2.setWindowCount(counter2.getWindowCount() + 1);
        counter2.setLastMs(j10);
        if (z10) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void recordSlotRekey(String listId, int removed, int added, long nowMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(listId, "listId");
        List<SlotRekey> listDropLast = this.slotRekeys;
        Iterator<SlotRekey> it2 = listDropLast.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            } else if (Intrinsics.areEqual(it2.next().getListId(), listId)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            SlotRekey slotRekey = listDropLast.get(i11);
            List listListOf = CollectionsKt.listOf(SlotRekey.copy$default(slotRekey, null, removed, added, slotRekey.getCount() + 1, nowMs, 1, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i10 != i11) {
                    arrayList.add(obj);
                }
                i10 = i12;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= 20) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new SlotRekey(listId, removed, added, 0, nowMs, 8, null)), (Iterable) listDropLast), Boolean.TRUE);
        }
        this.slotRekeys = (List) pair.component1();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final void setSheetGeometry(SheetGeometryEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (Intrinsics.areEqual(this._sheetGeometry, entry)) {
            return;
        }
        this._sheetGeometry = entry;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final List<ComponentRenders> snapshotComponents(long nowMs, int limit) {
        LinkedHashMap<String, Counter> linkedHashMap = this.counters;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry<String, Counter> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            Counter value = entry.getValue();
            boolean z10 = false;
            int ratePerSec = nowMs - value.getLastMs() > 1000 ? 0 : value.getRatePerSec();
            int total = value.getTotal();
            if (ratePerSec > this.outlierRatePerSec) {
                z10 = true;
            }
            arrayList.add(new ComponentRenders(key, total, ratePerSec, z10));
        }
        final Comparator comparator = new Comparator() { // from class: com.paytm.sprint.sdk.debug.RenderTraceBuffer$snapshotComponents$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((RenderTraceBuffer.ComponentRenders) t11).getOutlier()), Boolean.valueOf(((RenderTraceBuffer.ComponentRenders) t10).getOutlier()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.paytm.sprint.sdk.debug.RenderTraceBuffer$snapshotComponents$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                int iCompare = comparator.compare(t10, t11);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((RenderTraceBuffer.ComponentRenders) t11).getRatePerSec()), Integer.valueOf(((RenderTraceBuffer.ComponentRenders) t10).getRatePerSec()));
            }
        };
        return CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.paytm.sprint.sdk.debug.RenderTraceBuffer$snapshotComponents$$inlined$thenByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                int iCompare = comparator2.compare(t10, t11);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((RenderTraceBuffer.ComponentRenders) t11).getTotal()), Integer.valueOf(((RenderTraceBuffer.ComponentRenders) t10).getTotal()));
            }
        }), limit);
    }

    public final List<SectionEvent> snapshotSections() {
        return this.sectionEvents;
    }

    /* JADX INFO: renamed from: snapshotSheetGeometry, reason: from getter */
    public final SheetGeometryEntry get_sheetGeometry() {
        return this._sheetGeometry;
    }

    public final List<SlotRekey> snapshotSlotRekeys() {
        return this.slotRekeys;
    }

    public RenderTraceBuffer(int i10, int i11) {
        this.outlierRatePerSec = i10;
        this.maxComponents = i11;
        this.counters = new LinkedHashMap<>();
        this.sectionEvents = CollectionsKt.emptyList();
        this.slotRekeys = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public final void recordSection(SectionEvent event) {
        Intrinsics.checkNotNullParameter(event, pdEt.biBZAGWVVLHc);
        this.sectionEvents = CollectionsKt.plus((Collection) CollectionsKt.listOf(event), (Iterable) (this.sectionEvents.size() >= 40 ? CollectionsKt.dropLast(this.sectionEvents, 1) : this.sectionEvents));
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SlotRekey;", "", WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID, "", RFQ3AA8.GTM_KEY_PDP_OFFER_REMOVED, "", CJRConstants.TAB_ADDED, "count", "timestampMs", "", "<init>", "(Ljava/lang/String;IIIJ)V", "getListId", "()Ljava/lang/String;", "getRemoved", "()I", "getAdded", "getCount", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SlotRekey {
        public static final int $stable = 0;
        private final int added;
        private final int count;
        private final String listId;
        private final int removed;
        private final long timestampMs;

        public SlotRekey(String listId, int i10, int i11, int i12, long j10) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            this.listId = listId;
            this.removed = i10;
            this.added = i11;
            this.count = i12;
            this.timestampMs = j10;
        }

        public static /* synthetic */ SlotRekey copy$default(SlotRekey slotRekey, String str, int i10, int i11, int i12, long j10, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = slotRekey.listId;
            }
            if ((i13 & 2) != 0) {
                i10 = slotRekey.removed;
            }
            if ((i13 & 4) != 0) {
                i11 = slotRekey.added;
            }
            if ((i13 & 8) != 0) {
                i12 = slotRekey.count;
            }
            if ((i13 & 16) != 0) {
                j10 = slotRekey.timestampMs;
            }
            long j11 = j10;
            return slotRekey.copy(str, i10, i11, i12, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getListId() {
            return this.listId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRemoved() {
            return this.removed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAdded() {
            return this.added;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final SlotRekey copy(String listId, int removed, int added, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            return new SlotRekey(listId, removed, added, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotRekey)) {
                return false;
            }
            SlotRekey slotRekey = (SlotRekey) other;
            return Intrinsics.areEqual(this.listId, slotRekey.listId) && this.removed == slotRekey.removed && this.added == slotRekey.added && this.count == slotRekey.count && this.timestampMs == slotRekey.timestampMs;
        }

        public final int getAdded() {
            return this.added;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getListId() {
            return this.listId;
        }

        public final int getRemoved() {
            return this.removed;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((((this.listId.hashCode() * 31) + Integer.hashCode(this.removed)) * 31) + Integer.hashCode(this.added)) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "SlotRekey(listId=" + this.listId + ", removed=" + this.removed + ", added=" + this.added + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ SlotRekey(String str, int i10, int i11, int i12, long j10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, i11, (i13 & 8) != 0 ? 1 : i12, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003JZ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "", "heightPx", "", "heightDp", "", "settleMs", "", "renderCycle", "", "peekHeightPx", "seedHeightPx", "cacheKey", "<init>", "(IFJLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getHeightPx", "()I", "getHeightDp", "()F", "getSettleMs", "()J", "getRenderCycle", "()Ljava/lang/String;", "getPeekHeightPx", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeedHeightPx", "getCacheKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IFJLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SheetGeometryEntry {
        public static final int $stable = 0;
        private final String cacheKey;
        private final float heightDp;
        private final int heightPx;
        private final Integer peekHeightPx;
        private final String renderCycle;
        private final Integer seedHeightPx;
        private final long settleMs;

        public SheetGeometryEntry(int i10, float f10, long j10, String renderCycle, Integer num, Integer num2, String str) {
            Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
            this.heightPx = i10;
            this.heightDp = f10;
            this.settleMs = j10;
            this.renderCycle = renderCycle;
            this.peekHeightPx = num;
            this.seedHeightPx = num2;
            this.cacheKey = str;
        }

        public static /* synthetic */ SheetGeometryEntry copy$default(SheetGeometryEntry sheetGeometryEntry, int i10, float f10, long j10, String str, Integer num, Integer num2, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = sheetGeometryEntry.heightPx;
            }
            if ((i11 & 2) != 0) {
                f10 = sheetGeometryEntry.heightDp;
            }
            if ((i11 & 4) != 0) {
                j10 = sheetGeometryEntry.settleMs;
            }
            if ((i11 & 8) != 0) {
                str = sheetGeometryEntry.renderCycle;
            }
            if ((i11 & 16) != 0) {
                num = sheetGeometryEntry.peekHeightPx;
            }
            if ((i11 & 32) != 0) {
                num2 = sheetGeometryEntry.seedHeightPx;
            }
            if ((i11 & 64) != 0) {
                str2 = sheetGeometryEntry.cacheKey;
            }
            long j11 = j10;
            return sheetGeometryEntry.copy(i10, f10, j11, str, num, num2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHeightPx() {
            return this.heightPx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getHeightDp() {
            return this.heightDp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSettleMs() {
            return this.settleMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRenderCycle() {
            return this.renderCycle;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getPeekHeightPx() {
            return this.peekHeightPx;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getSeedHeightPx() {
            return this.seedHeightPx;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCacheKey() {
            return this.cacheKey;
        }

        public final SheetGeometryEntry copy(int heightPx, float heightDp, long settleMs, String renderCycle, Integer peekHeightPx, Integer seedHeightPx, String cacheKey) {
            Intrinsics.checkNotNullParameter(renderCycle, "renderCycle");
            return new SheetGeometryEntry(heightPx, heightDp, settleMs, renderCycle, peekHeightPx, seedHeightPx, cacheKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SheetGeometryEntry)) {
                return false;
            }
            SheetGeometryEntry sheetGeometryEntry = (SheetGeometryEntry) other;
            return this.heightPx == sheetGeometryEntry.heightPx && Float.compare(this.heightDp, sheetGeometryEntry.heightDp) == 0 && this.settleMs == sheetGeometryEntry.settleMs && Intrinsics.areEqual(this.renderCycle, sheetGeometryEntry.renderCycle) && Intrinsics.areEqual(this.peekHeightPx, sheetGeometryEntry.peekHeightPx) && Intrinsics.areEqual(this.seedHeightPx, sheetGeometryEntry.seedHeightPx) && Intrinsics.areEqual(this.cacheKey, sheetGeometryEntry.cacheKey);
        }

        public final String getCacheKey() {
            return this.cacheKey;
        }

        public final float getHeightDp() {
            return this.heightDp;
        }

        public final int getHeightPx() {
            return this.heightPx;
        }

        public final Integer getPeekHeightPx() {
            return this.peekHeightPx;
        }

        public final String getRenderCycle() {
            return this.renderCycle;
        }

        public final Integer getSeedHeightPx() {
            return this.seedHeightPx;
        }

        public final long getSettleMs() {
            return this.settleMs;
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.heightPx) * 31) + Float.hashCode(this.heightDp)) * 31) + Long.hashCode(this.settleMs)) * 31) + this.renderCycle.hashCode()) * 31;
            Integer num = this.peekHeightPx;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.seedHeightPx;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str = this.cacheKey;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "SheetGeometryEntry(heightPx=" + this.heightPx + ", heightDp=" + this.heightDp + ", settleMs=" + this.settleMs + ", renderCycle=" + this.renderCycle + ", peekHeightPx=" + this.peekHeightPx + ", seedHeightPx=" + this.seedHeightPx + ", cacheKey=" + this.cacheKey + ")";
        }

        public /* synthetic */ SheetGeometryEntry(int i10, float f10, long j10, String str, Integer num, Integer num2, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, f10, j10, str, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : num2, (i11 & 64) != 0 ? null : str2);
        }
    }

    public /* synthetic */ RenderTraceBuffer(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 30 : i10, (i12 & 2) != 0 ? 300 : i11);
    }
}
