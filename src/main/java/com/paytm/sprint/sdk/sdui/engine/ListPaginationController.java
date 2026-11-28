package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.debug.PaginationTraceBuffer;
import com.paytm.sprint.sdk.delegates.DataProviderPayload;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.platform.PlatformContextHolder;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0007R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b&\u0010$R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010,R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010,R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010,¨\u0006<"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ListPaginationController;", "", "", "initialCursor", "", "initialHasMore", "<init>", "(Ljava/lang/String;Z)V", "", "lastBatch", "mode", "terminal", AddMoneyConstants.THIRD_PARTY_ERROR, "", "recordDebug", "(ILjava/lang/String;ZLjava/lang/String;)V", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;", "pagination", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "resolvedSource", "storeAtWrapperPath", "itemsPath", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "currentCount", "maybeLoadNextPage", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$PaginationConfig;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cursor", "hasMore", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "Lkotlinx/coroutines/flow/ItX6BnZf;", "_isLoading", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "isLoading", "Lkotlinx/coroutines/flow/CWlPQz9u;", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "_hasMore", "getHasMore", "Ljava/lang/String;", "Llb/MY3jR;", "mutex", "Llb/MY3jR;", "lastRequestedCount", "I", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "debugTrace", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "getDebugTrace$sprint_sdk_release", "()Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "setDebugTrace$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;)V", "debugListId", "getDebugListId$sprint_sdk_release", "()Ljava/lang/String;", "setDebugListId$sprint_sdk_release", "(Ljava/lang/String;)V", "debugPage", "debugEndReachedFires", "debugItemsAppended", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListPaginationController {
    public static final int $stable = 8;
    private final kotlinx.coroutines.flow.ItX6BnZf _hasMore;
    private final kotlinx.coroutines.flow.ItX6BnZf _isLoading;
    private String cursor;
    private int debugEndReachedFires;
    private int debugItemsAppended;
    private String debugListId;
    private int debugPage;
    private PaginationTraceBuffer debugTrace;
    private final kotlinx.coroutines.flow.CWlPQz9u hasMore;
    private final kotlinx.coroutines.flow.CWlPQz9u isLoading;
    private int lastRequestedCount;
    private final p349lb.MY3jR mutex;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.ListPaginationController$maybeLoadNextPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.ListPaginationController", f = "ListPaginationController.kt", i = {0, 0, 0, 0}, l = {137}, m = "maybeLoadNextPage", n = {"this", "pagination", "itemsPath", "rootBind"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ListPaginationController.this.maybeLoadNextPage(null, null, null, null, null, 0, this);
        }
    }

    public ListPaginationController() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    private final void recordDebug(int lastBatch, String mode, boolean terminal, String error) {
        PaginationTraceBuffer paginationTraceBuffer = this.debugTrace;
        if (paginationTraceBuffer == null) {
            return;
        }
        paginationTraceBuffer.record(new PaginationTraceBuffer.PaginationEntry(this.debugListId, this.debugPage, this.debugEndReachedFires, this.debugItemsAppended, lastBatch, mode, terminal, error, TimeUtils_androidKt.currentTimeMillis()));
    }

    public static /* synthetic */ void reset$default(ListPaginationController listPaginationController, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        listPaginationController.reset(str, z10);
    }

    /* JADX INFO: renamed from: getDebugListId$sprint_sdk_release, reason: from getter */
    public final String getDebugListId() {
        return this.debugListId;
    }

    /* JADX INFO: renamed from: getDebugTrace$sprint_sdk_release, reason: from getter */
    public final PaginationTraceBuffer getDebugTrace() {
        return this.debugTrace;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getHasMore() {
        return this.hasMore;
    }

    /* JADX INFO: renamed from: isLoading, reason: from getter */
    public final kotlinx.coroutines.flow.CWlPQz9u getIsLoading() {
        return this.isLoading;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0201  */
    /* JADX WARN: Code duplicated, block: B:105:0x020f A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0213  */
    /* JADX WARN: Code duplicated, block: B:108:0x0215  */
    /* JADX WARN: Code duplicated, block: B:111:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0223 A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x022f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0234 A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x023a A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x023f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242 A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x024f A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0257  */
    /* JADX WARN: Code duplicated, block: B:130:0x0264  */
    /* JADX WARN: Code duplicated, block: B:64:0x0163 A[Catch: all -> 0x0196, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x019a A[Catch: all -> 0x0196, TRY_ENTER, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a2 A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01de A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e4 A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ee A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe A[Catch: all -> 0x0196, TryCatch #2 {all -> 0x0196, blocks: (B:61:0x0157, B:64:0x0163, B:69:0x019a, B:71:0x01a2, B:73:0x01a6, B:84:0x01ce, B:86:0x01da, B:88:0x01de, B:91:0x01e4, B:93:0x01ea, B:95:0x01ee, B:97:0x01fa, B:99:0x01fe, B:102:0x0204, B:104:0x020a, B:109:0x0216, B:112:0x0223, B:114:0x0230, B:116:0x0234, B:119:0x023a, B:122:0x0242, B:123:0x0246, B:125:0x024f, B:126:0x0252, B:128:0x0258, B:131:0x0265, B:105:0x020f, B:77:0x01bd, B:80:0x01c5), top: B:146:0x0157 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object maybeLoadNextPage(LayoutComponent.PaginationConfig paginationConfig, DataProviderSourceConfig dataProviderSourceConfig, String str, String str2, BindsValue bindsValue, int i10, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        BindsValue bindsValue2;
        boolean z10;
        int i11;
        ListPaginationController listPaginationController;
        BindsValue rootScope;
        PlatformContext context;
        ListPaginationController listPaginationController2;
        DataProviderSourceConfig dataProviderSourceConfigCopy$default;
        Object objFetchSource;
        String str3;
        ListPaginationController listPaginationController3;
        DataProviderPayload dataProviderPayload;
        JsonElement mergeJson;
        JsonObject jsonObject;
        String lowerCase;
        int i12;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String strDUI84;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        boolean zBooleanValue;
        int size;
        JsonElement jsonElement3;
        JsonArray jsonArray;
        List<? extends JsonElement> listEmptyList;
        Boolean boolOsx7Pl0E;
        LayoutComponent.PaginationConfig paginationConfig2 = paginationConfig;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i13 = anonymousClass1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i13 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i14 = anonymousClass2.label;
        if (i14 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.lastRequestedCount == -1) {
                bindsValue2 = bindsValue;
                Pair<String, Boolean> initialPaginationState = ListPaginationControllerKt.readInitialPaginationState(bindsValue2, str, paginationConfig2);
                String strComponent1 = initialPaginationState.component1();
                boolean zBooleanValue2 = initialPaginationState.component2().booleanValue();
                this.cursor = strComponent1;
                this._hasMore.setValue(Boxing.boxBoolean(zBooleanValue2));
            } else {
                bindsValue2 = bindsValue;
            }
            if (!((Boolean) this._hasMore.getValue()).booleanValue() || ((Boolean) this._isLoading.getValue()).booleanValue()) {
                return Unit.INSTANCE;
            }
            if (i10 == this.lastRequestedCount) {
                return Unit.INSTANCE;
            }
            if (!p349lb.MY3jR.C1543MY3jR.aXYSYCVY(this.mutex, null, 1, null)) {
                return Unit.INSTANCE;
            }
            this.debugEndReachedFires++;
            try {
                this._isLoading.setValue(Boxing.boxBoolean(true));
                this.lastRequestedCount = i10;
                rootScope = bindsValue2.getRootScope();
                try {
                    try {
                        context = PlatformContextHolder.INSTANCE.getContext();
                    } catch (Exception unused) {
                        context = null;
                    }
                    String method = paginationConfig2.getMethod();
                    if (method == null || (dataProviderSourceConfigCopy$default = DataProviderSourceConfig.copy$default(dataProviderSourceConfig, null, method, null, null, null, null, null, null, null, null, null, null, 4093, null)) == null) {
                        dataProviderSourceConfigCopy$default = dataProviderSourceConfig;
                    }
                    Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                    mapCreateMapBuilder.putAll(dataProviderSourceConfigCopy$default.getArgs());
                    String str4 = this.cursor;
                    if (str4 != null) {
                    }
                    Integer pageSize = paginationConfig2.getPageSize();
                    if (pageSize != null) {
                        mapCreateMapBuilder.put(paginationConfig2.getPageSizeArg(), String.valueOf(pageSize.intValue()));
                    }
                    Map<String, String> mapBuild = MapsKt.build(mapCreateMapBuilder);
                    DataProviderResolutionEngine dataProviderResolutionEngine = DataProviderResolutionEngine.INSTANCE;
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = paginationConfig2;
                    anonymousClass2.L$2 = str2;
                    anonymousClass2.L$3 = rootScope;
                    anonymousClass2.label = 1;
                    PlatformContext platformContext = context;
                    z10 = false;
                    DataProviderSourceConfig dataProviderSourceConfig2 = dataProviderSourceConfigCopy$default;
                    i11 = 1;
                    try {
                        objFetchSource = dataProviderResolutionEngine.fetchSource(dataProviderSourceConfig2, platformContext, bindsValue, rootScope, mapBuild, null, null, anonymousClass2);
                        if (objFetchSource == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        listPaginationController3 = this;
                        dataProviderPayload = (DataProviderPayload) ((ResponseResult) objFetchSource).getOrNull();
                        if (dataProviderPayload == null) {
                            listPaginationController3.lastRequestedCount = -1;
                            String lowerCase2 = paginationConfig2.getMode().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            listPaginationController3.recordDebug(z10 ? 1 : 0, lowerCase2, (((Boolean) listPaginationController3._hasMore.getValue()).booleanValue() ? 1 : 0) ^ i11, "page fetch failed");
                            Unit unit = Unit.INSTANCE;
                            listPaginationController3._isLoading.setValue(Boxing.boxBoolean(z10));
                            p349lb.MY3jR.C1543MY3jR.eLbhX59K(listPaginationController3.mutex, null, i11, null);
                            return unit;
                        }
                        mergeJson = dataProviderPayload.getMergeJson();
                        if (mergeJson instanceof JsonObject) {
                            jsonObject = (JsonObject) mergeJson;
                        } else {
                            jsonObject = null;
                        }
                        lowerCase = paginationConfig2.getMode().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, "merge")) {
                            i12 = z10 ? 1 : 0;
                        } else {
                            i12 = i11;
                        }
                        if (jsonObject != null) {
                            jsonElement = (JsonElement) jsonObject.get(paginationConfig2.getNextCursorField());
                        } else {
                            jsonElement = null;
                        }
                        if (jsonElement instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) jsonElement;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            strDUI84 = Db.JQAVH.dUI84(jsonPrimitive);
                        } else {
                            strDUI84 = null;
                        }
                        listPaginationController3.cursor = strDUI84;
                        if (jsonObject != null) {
                            jsonElement2 = (JsonElement) jsonObject.get(paginationConfig2.getHasMoreField());
                        } else {
                            jsonElement2 = null;
                        }
                        if (jsonElement2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 == null) {
                            if (listPaginationController3.cursor != null) {
                                zBooleanValue = i11;
                            } else {
                                zBooleanValue = z10 ? 1 : 0;
                            }
                        } else if (listPaginationController3.cursor != null) {
                            zBooleanValue = i11;
                        } else {
                            zBooleanValue = z10 ? 1 : 0;
                        }
                        listPaginationController3._hasMore.setValue(Boxing.boxBoolean(zBooleanValue));
                        if (i12 == 0) {
                            if (jsonObject != null) {
                                jsonElement3 = (JsonElement) jsonObject.get(paginationConfig2.getItemsField());
                            } else {
                                jsonElement3 = null;
                            }
                            if (jsonElement3 instanceof JsonArray) {
                                jsonArray = (JsonArray) jsonElement3;
                            } else {
                                jsonArray = null;
                            }
                            if (jsonArray != null) {
                                listEmptyList = CollectionsKt.toList(jsonArray);
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (!listEmptyList.isEmpty()) {
                                rootScope.appendToArrayAtPath(str3, listEmptyList);
                            }
                            size = listEmptyList.size();
                        } else {
                            size = z10 ? 1 : 0;
                        }
                        listPaginationController3.debugPage += i11;
                        listPaginationController3.debugItemsAppended += size;
                        listPaginationController3.recordDebug(size, i12 != 0 ? "reactive" : "merge", !zBooleanValue, null);
                        listPaginationController3._isLoading.setValue(Boxing.boxBoolean(z10));
                        p349lb.MY3jR.C1543MY3jR.eLbhX59K(listPaginationController3.mutex, null, i11, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        listPaginationController = this;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    listPaginationController2 = this;
                    z10 = false;
                    i11 = 1;
                    listPaginationController = listPaginationController2;
                }
            } catch (Throwable th4) {
                th = th4;
                z10 = false;
                i11 = 1;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BindsValue bindsValue3 = (BindsValue) anonymousClass2.L$3;
            String str5 = (String) anonymousClass2.L$2;
            LayoutComponent.PaginationConfig paginationConfig3 = (LayoutComponent.PaginationConfig) anonymousClass2.L$1;
            listPaginationController2 = (ListPaginationController) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                rootScope = bindsValue3;
                paginationConfig2 = paginationConfig3;
                str3 = str5;
                z10 = false;
                listPaginationController3 = listPaginationController2;
                objFetchSource = obj;
                i11 = 1;
                try {
                    dataProviderPayload = (DataProviderPayload) ((ResponseResult) objFetchSource).getOrNull();
                    if (dataProviderPayload == null) {
                        listPaginationController3.lastRequestedCount = -1;
                        String lowerCase3 = paginationConfig2.getMode().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        listPaginationController3.recordDebug(z10 ? 1 : 0, lowerCase3, (((Boolean) listPaginationController3._hasMore.getValue()).booleanValue() ? 1 : 0) ^ i11, "page fetch failed");
                        Unit unit2 = Unit.INSTANCE;
                        listPaginationController3._isLoading.setValue(Boxing.boxBoolean(z10));
                        p349lb.MY3jR.C1543MY3jR.eLbhX59K(listPaginationController3.mutex, null, i11, null);
                        return unit2;
                    }
                    mergeJson = dataProviderPayload.getMergeJson();
                    if (mergeJson instanceof JsonObject) {
                        jsonObject = (JsonObject) mergeJson;
                    } else {
                        jsonObject = null;
                    }
                    lowerCase = paginationConfig2.getMode().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, "merge") && (Intrinsics.areEqual(lowerCase, "reactive") || dataProviderPayload.getReactive() != null)) {
                        i12 = i11;
                    } else {
                        i12 = z10 ? 1 : 0;
                    }
                    if (jsonObject != null) {
                        jsonElement = (JsonElement) jsonObject.get(paginationConfig2.getNextCursorField());
                    } else {
                        jsonElement = null;
                    }
                    if (jsonElement instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) jsonElement;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        strDUI84 = Db.JQAVH.dUI84(jsonPrimitive);
                    } else {
                        strDUI84 = null;
                    }
                    listPaginationController3.cursor = strDUI84;
                    if (jsonObject != null) {
                        jsonElement2 = (JsonElement) jsonObject.get(paginationConfig2.getHasMoreField());
                    } else {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 instanceof JsonPrimitive) {
                        jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                    } else {
                        jsonPrimitive2 = null;
                    }
                    if (jsonPrimitive2 == null && (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive2)) != null) {
                        zBooleanValue = boolOsx7Pl0E.booleanValue();
                    } else if (listPaginationController3.cursor != null) {
                        zBooleanValue = i11;
                    } else {
                        zBooleanValue = z10 ? 1 : 0;
                    }
                    listPaginationController3._hasMore.setValue(Boxing.boxBoolean(zBooleanValue));
                    if (i12 == 0) {
                        if (jsonObject != null) {
                            jsonElement3 = (JsonElement) jsonObject.get(paginationConfig2.getItemsField());
                        } else {
                            jsonElement3 = null;
                        }
                        if (jsonElement3 instanceof JsonArray) {
                            jsonArray = (JsonArray) jsonElement3;
                        } else {
                            jsonArray = null;
                        }
                        if (jsonArray != null) {
                            listEmptyList = CollectionsKt.toList(jsonArray);
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (!listEmptyList.isEmpty()) {
                            rootScope.appendToArrayAtPath(str3, listEmptyList);
                        }
                        size = listEmptyList.size();
                    } else {
                        size = z10 ? 1 : 0;
                    }
                    listPaginationController3.debugPage += i11;
                    listPaginationController3.debugItemsAppended += size;
                    listPaginationController3.recordDebug(size, i12 != 0 ? "reactive" : "merge", !zBooleanValue, null);
                    listPaginationController3._isLoading.setValue(Boxing.boxBoolean(z10));
                    p349lb.MY3jR.C1543MY3jR.eLbhX59K(listPaginationController3.mutex, null, i11, null);
                    return Unit.INSTANCE;
                } catch (Throwable th5) {
                    th = th5;
                    listPaginationController = listPaginationController3;
                }
            } catch (Throwable th6) {
                th = th6;
                z10 = false;
                i11 = 1;
                listPaginationController = listPaginationController2;
            }
        }
        listPaginationController._isLoading.setValue(Boxing.boxBoolean(z10));
        p349lb.MY3jR.C1543MY3jR.eLbhX59K(listPaginationController.mutex, null, i11, null);
        throw th;
    }

    public final void reset(String cursor, boolean hasMore) {
        this.cursor = cursor;
        this._hasMore.setValue(Boolean.valueOf(hasMore));
        this.lastRequestedCount = -1;
    }

    public final void setDebugListId$sprint_sdk_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.debugListId = str;
    }

    public final void setDebugTrace$sprint_sdk_release(PaginationTraceBuffer paginationTraceBuffer) {
        this.debugTrace = paginationTraceBuffer;
    }

    public ListPaginationController(String str, boolean z10) {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this._isLoading = itX6BnZfEszJ2B0a;
        this.isLoading = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a2 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(Boolean.valueOf(z10));
        this._hasMore = itX6BnZfEszJ2B0a2;
        this.hasMore = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        this.cursor = str;
        this.mutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.lastRequestedCount = -1;
        this.debugListId = "";
        this.debugPage = 1;
    }

    public /* synthetic */ ListPaginationController(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? true : z10);
    }
}
