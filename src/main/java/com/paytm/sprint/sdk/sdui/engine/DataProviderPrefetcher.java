package com.paytm.sprint.sdk.sdui.engine;

import Jk.lHPv.dmEsJK;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003!\"#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0002JX\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b0\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\nH\u0002¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher;", "", "<init>", "()V", "collectTasks", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$Task;", p497q7.SFMiYa.FILTER_TYPE_TREE, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "rootBind", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "runTasks", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$PrefetchStats;", "tasks", "(Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "walk", "", "component", "scope", "", "walkList", "itemTemplate", "itemTemplates", "", "", "itemTypeKey", "itemTypeExpr", "itemsPath", "hasPrefetch", "", "structuralChildren", "resolveItemsArray", "Lkotlinx/serialization/json/JsonArray;", "Task", "PrefetchStats", "TaskOutcome", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderPrefetcher {
    public static final int $stable = 0;
    public static final DataProviderPrefetcher INSTANCE = new DataProviderPrefetcher();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$PrefetchStats;", "", "requested", "", DataTraceBuffer.STATUS_SEEDED, "failed", "taskOutcomes", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$TaskOutcome;", "<init>", "(IIILjava/util/List;)V", "getRequested", "()I", "getSeeded", "getFailed", "getTaskOutcomes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PrefetchStats {
        public static final int $stable = 8;
        private final int failed;
        private final int requested;
        private final int seeded;
        private final List<TaskOutcome> taskOutcomes;

        public PrefetchStats(int i10, int i11, int i12, List<TaskOutcome> taskOutcomes) {
            Intrinsics.checkNotNullParameter(taskOutcomes, "taskOutcomes");
            this.requested = i10;
            this.seeded = i11;
            this.failed = i12;
            this.taskOutcomes = taskOutcomes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrefetchStats copy$default(PrefetchStats prefetchStats, int i10, int i11, int i12, List list, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i10 = prefetchStats.requested;
            }
            if ((i13 & 2) != 0) {
                i11 = prefetchStats.seeded;
            }
            if ((i13 & 4) != 0) {
                i12 = prefetchStats.failed;
            }
            if ((i13 & 8) != 0) {
                list = prefetchStats.taskOutcomes;
            }
            return prefetchStats.copy(i10, i11, i12, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRequested() {
            return this.requested;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSeeded() {
            return this.seeded;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFailed() {
            return this.failed;
        }

        public final List<TaskOutcome> component4() {
            return this.taskOutcomes;
        }

        public final PrefetchStats copy(int requested, int seeded, int failed, List<TaskOutcome> taskOutcomes) {
            Intrinsics.checkNotNullParameter(taskOutcomes, "taskOutcomes");
            return new PrefetchStats(requested, seeded, failed, taskOutcomes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrefetchStats)) {
                return false;
            }
            PrefetchStats prefetchStats = (PrefetchStats) other;
            return this.requested == prefetchStats.requested && this.seeded == prefetchStats.seeded && this.failed == prefetchStats.failed && Intrinsics.areEqual(this.taskOutcomes, prefetchStats.taskOutcomes);
        }

        public final int getFailed() {
            return this.failed;
        }

        public final int getRequested() {
            return this.requested;
        }

        public final int getSeeded() {
            return this.seeded;
        }

        public final List<TaskOutcome> getTaskOutcomes() {
            return this.taskOutcomes;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.requested) * 31) + Integer.hashCode(this.seeded)) * 31) + Integer.hashCode(this.failed)) * 31) + this.taskOutcomes.hashCode();
        }

        public String toString() {
            return "PrefetchStats(requested=" + this.requested + ", seeded=" + this.seeded + ", failed=" + this.failed + dmEsJK.kdmTEydvu + this.taskOutcomes + ")";
        }

        public /* synthetic */ PrefetchStats(int i10, int i11, int i12, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, i12, (i13 & 8) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$Task;", "", "config", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "scope", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)V", "getConfig", "()Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "getScope", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task {
        public static final int $stable = 8;
        private final ResolvedDataProviderConfig config;
        private final BindsValue scope;

        public Task(ResolvedDataProviderConfig config, BindsValue scope) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.config = config;
            this.scope = scope;
        }

        public static /* synthetic */ Task copy$default(Task task, ResolvedDataProviderConfig resolvedDataProviderConfig, BindsValue bindsValue, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                resolvedDataProviderConfig = task.config;
            }
            if ((i10 & 2) != 0) {
                bindsValue = task.scope;
            }
            return task.copy(resolvedDataProviderConfig, bindsValue);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ResolvedDataProviderConfig getConfig() {
            return this.config;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BindsValue getScope() {
            return this.scope;
        }

        public final Task copy(ResolvedDataProviderConfig config, BindsValue scope) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new Task(config, scope);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return Intrinsics.areEqual(this.config, task.config) && Intrinsics.areEqual(this.scope, task.scope);
        }

        public final ResolvedDataProviderConfig getConfig() {
            return this.config;
        }

        public final BindsValue getScope() {
            return this.scope;
        }

        public int hashCode() {
            return (this.config.hashCode() * 31) + this.scope.hashCode();
        }

        public String toString() {
            return "Task(config=" + this.config + ", scope=" + this.scope + ")";
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher$runTasks$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher", f = "DataProviderPrefetcher.kt", i = {0, 0, 0, 0, 0, 0}, l = {87}, m = "runTasks", n = {"tasks", "rootBind", "outcomes", "storeAt", DataTraceBuffer.STATUS_SEEDED, "failed"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "I$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataProviderPrefetcher.this.runTasks(null, null, this);
        }
    }

    private DataProviderPrefetcher() {
    }

    private final boolean hasPrefetch(LayoutComponent component) {
        DataProviderConfig dataProvider = component.getDataProvider();
        if (dataProvider != null && dataProvider.getMayPrefetch()) {
            return true;
        }
        List<LayoutComponent> listStructuralChildren = structuralChildren(component);
        if ((listStructuralChildren instanceof Collection) && listStructuralChildren.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = listStructuralChildren.iterator();
        while (it2.hasNext()) {
            if (INSTANCE.hasPrefetch((LayoutComponent) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final JsonArray resolveItemsArray(String itemsPath, BindsValue scope) {
        if (StringsKt.isBlank(itemsPath)) {
            return null;
        }
        JsonElement jsonElementResolveToJsonElement = scope.resolveToJsonElement(itemsPath);
        if (jsonElementResolveToJsonElement instanceof JsonArray) {
            return (JsonArray) jsonElementResolveToJsonElement;
        }
        return null;
    }

    private final List<LayoutComponent> structuralChildren(LayoutComponent component) {
        LayoutComponent content;
        if (component instanceof LayoutComponent.LazyList) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) component;
            LayoutComponent itemTemplate = lazyList.getItemTemplate();
            if (itemTemplate != null) {
                listCreateListBuilder.add(itemTemplate);
            }
            listCreateListBuilder.addAll(lazyList.getItemTemplates().values());
            LayoutComponent emptyView = lazyList.getEmptyView();
            if (emptyView != null) {
                listCreateListBuilder.add(emptyView);
            }
            LayoutComponent loadingView = lazyList.getLoadingView();
            if (loadingView != null) {
                listCreateListBuilder.add(loadingView);
            }
            LayoutComponent.LazyListScrollIndicator scrollIndicator = lazyList.getScrollIndicator();
            if (scrollIndicator != null && (content = scrollIndicator.getContent()) != null) {
                listCreateListBuilder.add(content);
            }
            return CollectionsKt.build(listCreateListBuilder);
        }
        if (component instanceof LayoutComponent.LazyGrid) {
            List listCreateListBuilder2 = CollectionsKt.createListBuilder();
            LayoutComponent.LazyGrid lazyGrid = (LayoutComponent.LazyGrid) component;
            LayoutComponent itemTemplate2 = lazyGrid.getItemTemplate();
            if (itemTemplate2 != null) {
                listCreateListBuilder2.add(itemTemplate2);
            }
            listCreateListBuilder2.addAll(lazyGrid.getItemTemplates().values());
            LayoutComponent emptyView2 = lazyGrid.getEmptyView();
            if (emptyView2 != null) {
                listCreateListBuilder2.add(emptyView2);
            }
            LayoutComponent loadingView2 = lazyGrid.getLoadingView();
            if (loadingView2 != null) {
                listCreateListBuilder2.add(loadingView2);
            }
            return CollectionsKt.build(listCreateListBuilder2);
        }
        if (component instanceof LayoutComponent.Column) {
            return ((LayoutComponent.Column) component).getChildren();
        }
        if (component instanceof LayoutComponent.Row) {
            return ((LayoutComponent.Row) component).getChildren();
        }
        if (component instanceof LayoutComponent.Box) {
            return ((LayoutComponent.Box) component).getChildren();
        }
        if (component instanceof LayoutComponent.Card) {
            return ((LayoutComponent.Card) component).getChildren();
        }
        if (component instanceof LayoutComponent.CollapsingLayout) {
            List listCreateListBuilder3 = CollectionsKt.createListBuilder();
            LayoutComponent.CollapsingLayout collapsingLayout = (LayoutComponent.CollapsingLayout) component;
            listCreateListBuilder3.add(collapsingLayout.getTopBar());
            listCreateListBuilder3.add(collapsingLayout.getContent());
            LayoutComponent pinnedSlot = collapsingLayout.getPinnedSlot();
            if (pinnedSlot != null) {
                listCreateListBuilder3.add(pinnedSlot);
            }
            return CollectionsKt.build(listCreateListBuilder3);
        }
        if (component instanceof LayoutComponent.Tabs) {
            return ((LayoutComponent.Tabs) component).getContent();
        }
        if (component instanceof LayoutComponent.Dialog) {
            return CollectionsKt.listOfNotNull(((LayoutComponent.Dialog) component).getContent());
        }
        if (component instanceof LayoutComponent.BottomSheet) {
            return CollectionsKt.listOfNotNull(((LayoutComponent.BottomSheet) component).getContent());
        }
        if (component instanceof LayoutComponent.TopBar) {
            List listCreateListBuilder4 = CollectionsKt.createListBuilder();
            LayoutComponent.TopBar topBar = (LayoutComponent.TopBar) component;
            LayoutComponent navigationIcon = topBar.getNavigationIcon();
            if (navigationIcon != null) {
                listCreateListBuilder4.add(navigationIcon);
            }
            listCreateListBuilder4.addAll(topBar.getToolbarActions());
            listCreateListBuilder4.add(topBar.getContent());
            return CollectionsKt.build(listCreateListBuilder4);
        }
        if ((component instanceof LayoutComponent.RefNode) || (component instanceof LayoutComponent.Text) || (component instanceof LayoutComponent.RichText) || (component instanceof LayoutComponent.Button) || (component instanceof LayoutComponent.Image) || (component instanceof LayoutComponent.Icon) || (component instanceof LayoutComponent.Divider) || (component instanceof LayoutComponent.Spacer) || (component instanceof LayoutComponent.Rive) || (component instanceof LayoutComponent.Lottie) || (component instanceof LayoutComponent.LinearProgress) || (component instanceof LayoutComponent.CircularProgress) || (component instanceof LayoutComponent.TextField) || (component instanceof LayoutComponent.SearchBar) || (component instanceof LayoutComponent.Checkbox) || (component instanceof LayoutComponent.Switch) || (component instanceof LayoutComponent.Custom)) {
            return CollectionsKt.emptyList();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void walk(LayoutComponent component, BindsValue scope, List<Task> tasks) {
        LayoutComponent content;
        ResolvedDataProviderConfig resolvedDataProviderConfigResolve;
        DataProviderConfig dataProvider = component.getDataProvider();
        if (dataProvider != null) {
            if (!dataProvider.getMayPrefetch()) {
                dataProvider = null;
            }
            if (dataProvider != null && (resolvedDataProviderConfigResolve = DataProviderResolver.INSTANCE.resolve(dataProvider, scope)) != null) {
                ResolvedDataProviderConfig resolvedDataProviderConfig = resolvedDataProviderConfigResolve.getPrefetch() ? resolvedDataProviderConfigResolve : null;
                if (resolvedDataProviderConfig != null) {
                    tasks.add(new Task(resolvedDataProviderConfig, scope));
                }
            }
        }
        if (component instanceof LayoutComponent.LazyList) {
            LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) component;
            walkList(lazyList.getItemTemplate(), lazyList.getItemTemplates(), lazyList.getItemTypeKey(), lazyList.getItemTypeExpr(), lazyList.getItems(), scope, tasks);
            LayoutComponent emptyView = lazyList.getEmptyView();
            if (emptyView != null) {
                INSTANCE.walk(emptyView, scope, tasks);
            }
            LayoutComponent loadingView = lazyList.getLoadingView();
            if (loadingView != null) {
                INSTANCE.walk(loadingView, scope, tasks);
            }
            LayoutComponent.LazyListScrollIndicator scrollIndicator = lazyList.getScrollIndicator();
            if (scrollIndicator == null || (content = scrollIndicator.getContent()) == null) {
                return;
            }
            INSTANCE.walk(content, scope, tasks);
            return;
        }
        if (!(component instanceof LayoutComponent.LazyGrid)) {
            Iterator<T> it2 = structuralChildren(component).iterator();
            while (it2.hasNext()) {
                INSTANCE.walk((LayoutComponent) it2.next(), scope, tasks);
            }
            return;
        }
        LayoutComponent.LazyGrid lazyGrid = (LayoutComponent.LazyGrid) component;
        walkList(lazyGrid.getItemTemplate(), lazyGrid.getItemTemplates(), lazyGrid.getItemTypeKey(), lazyGrid.getItemTypeExpr(), lazyGrid.getItems(), scope, tasks);
        LayoutComponent emptyView2 = lazyGrid.getEmptyView();
        if (emptyView2 != null) {
            INSTANCE.walk(emptyView2, scope, tasks);
        }
        LayoutComponent loadingView2 = lazyGrid.getLoadingView();
        if (loadingView2 != null) {
            INSTANCE.walk(loadingView2, scope, tasks);
        }
    }

    private final void walkList(LayoutComponent itemTemplate, Map<String, ? extends LayoutComponent> itemTemplates, String itemTypeKey, String itemTypeExpr, String itemsPath, BindsValue scope, List<Task> tasks) {
        JsonArray<JsonElement> jsonArrayResolveItemsArray;
        String strResolveListRowTemplateKey;
        LayoutComponent layoutComponent;
        boolean z10 = false;
        boolean zHasPrefetch = itemTemplate != null ? INSTANCE.hasPrefetch(itemTemplate) : false;
        Collection<? extends LayoutComponent> collectionValues = itemTemplates.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                if (INSTANCE.hasPrefetch((LayoutComponent) it2.next())) {
                    z10 = true;
                    break;
                }
            }
        }
        if ((zHasPrefetch || z10) && (jsonArrayResolveItemsArray = resolveItemsArray(itemsPath, scope)) != null) {
            for (JsonElement jsonElement : jsonArrayResolveItemsArray) {
                BindsValue bindsValueWithItemContext$default = BindsValue.withItemContext$default(scope, jsonElement, null, 2, null);
                if (itemTemplate != null && zHasPrefetch) {
                    walk(itemTemplate, bindsValueWithItemContext$default, tasks);
                }
                if (z10 && !itemTemplates.isEmpty() && (strResolveListRowTemplateKey = scope.resolveListRowTemplateKey(jsonElement, itemTypeKey, itemTypeExpr)) != null && (layoutComponent = itemTemplates.get(strResolveListRowTemplateKey)) != null) {
                    walk(layoutComponent, bindsValueWithItemContext$default, tasks);
                }
            }
        }
    }

    public final List<Task> collectTasks(LayoutComponent tree, BindsValue rootBind) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(rootBind, "rootBind");
        if (!hasPrefetch(tree)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        walk(tree, rootBind, arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df A[Catch: Exception -> 0x00cc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00cc, blocks: (B:28:0x00c2, B:35:0x00df), top: B:77:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5 A[Catch: Exception -> 0x0139, TryCatch #1 {Exception -> 0x0139, blocks: (B:26:0x00ba, B:33:0x00d9, B:39:0x00e8, B:41:0x00f5, B:45:0x00fe, B:49:0x0107), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x013d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0141  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145 A[Catch: Exception -> 0x0136, TryCatch #2 {Exception -> 0x0136, blocks: (B:51:0x010e, B:67:0x015a, B:60:0x0145, B:63:0x014e), top: B:81:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e A[Catch: Exception -> 0x0136, TryCatch #2 {Exception -> 0x0136, blocks: (B:51:0x010e, B:67:0x015a, B:60:0x0145, B:63:0x014e), top: B:81:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b1 -> B:79:0x00ba). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runTasks(java.util.List<com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher.Task> r28, com.paytm.sprint.sdk.sdui.engine.BindsValue r29, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher.PrefetchStats> r30) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher.runTasks(java.util.List, com.paytm.sprint.sdk.sdui.engine.BindsValue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderPrefetcher$TaskOutcome;", "", "storeAt", "", "result", "errorMessage", "skipReresolve", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getStoreAt", "()Ljava/lang/String;", "getResult", "getErrorMessage", "getSkipReresolve", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TaskOutcome {
        public static final int $stable = 0;
        private final String errorMessage;
        private final String result;
        private final boolean skipReresolve;
        private final String storeAt;

        public TaskOutcome(String storeAt, String result, String str, boolean z10) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(result, "result");
            this.storeAt = storeAt;
            this.result = result;
            this.errorMessage = str;
            this.skipReresolve = z10;
        }

        public static /* synthetic */ TaskOutcome copy$default(TaskOutcome taskOutcome, String str, String str2, String str3, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = taskOutcome.storeAt;
            }
            if ((i10 & 2) != 0) {
                str2 = taskOutcome.result;
            }
            if ((i10 & 4) != 0) {
                str3 = taskOutcome.errorMessage;
            }
            if ((i10 & 8) != 0) {
                z10 = taskOutcome.skipReresolve;
            }
            return taskOutcome.copy(str, str2, str3, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreAt() {
            return this.storeAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSkipReresolve() {
            return this.skipReresolve;
        }

        public final TaskOutcome copy(String storeAt, String result, String errorMessage, boolean skipReresolve) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(result, "result");
            return new TaskOutcome(storeAt, result, errorMessage, skipReresolve);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskOutcome)) {
                return false;
            }
            TaskOutcome taskOutcome = (TaskOutcome) other;
            return Intrinsics.areEqual(this.storeAt, taskOutcome.storeAt) && Intrinsics.areEqual(this.result, taskOutcome.result) && Intrinsics.areEqual(this.errorMessage, taskOutcome.errorMessage) && this.skipReresolve == taskOutcome.skipReresolve;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getResult() {
            return this.result;
        }

        public final boolean getSkipReresolve() {
            return this.skipReresolve;
        }

        public final String getStoreAt() {
            return this.storeAt;
        }

        public int hashCode() {
            int iHashCode = ((this.storeAt.hashCode() * 31) + this.result.hashCode()) * 31;
            String str = this.errorMessage;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.skipReresolve);
        }

        public String toString() {
            return "TaskOutcome(storeAt=" + this.storeAt + ", result=" + this.result + ", errorMessage=" + this.errorMessage + ", skipReresolve=" + this.skipReresolve + ")";
        }

        public /* synthetic */ TaskOutcome(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
        }
    }
}
