package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0003R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/ParentReferenceViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "id", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "actionDispatcher", "", "put", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;)V", "Lcom/paytm/sprint/sdk/ParentReferenceViewModel$ParentReferences;", CJRConstants.KEY_ACTION_GET, "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/ParentReferenceViewModel$ParentReferences;", "remove", "(Ljava/lang/String;)V", "onCleared", "", "references", "Ljava/util/Map;", "ParentReferences", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParentReferenceViewModel extends androidx.lifecycle.Q5YIo {
    public static final int $stable = 8;
    private final Map<String, ParentReferences> references = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/ParentReferenceViewModel$ParentReferences;", "", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "actionDispatcher", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;)V", "getStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "getActionDispatcher", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParentReferences {
        public static final int $stable = 8;
        private final ActionDispatcher actionDispatcher;
        private final StateProvider stateProvider;

        public ParentReferences(StateProvider stateProvider, ActionDispatcher actionDispatcher) {
            Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
            Intrinsics.checkNotNullParameter(actionDispatcher, "actionDispatcher");
            this.stateProvider = stateProvider;
            this.actionDispatcher = actionDispatcher;
        }

        public static /* synthetic */ ParentReferences copy$default(ParentReferences parentReferences, StateProvider stateProvider, ActionDispatcher actionDispatcher, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                stateProvider = parentReferences.stateProvider;
            }
            if ((i10 & 2) != 0) {
                actionDispatcher = parentReferences.actionDispatcher;
            }
            return parentReferences.copy(stateProvider, actionDispatcher);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StateProvider getStateProvider() {
            return this.stateProvider;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ActionDispatcher getActionDispatcher() {
            return this.actionDispatcher;
        }

        public final ParentReferences copy(StateProvider stateProvider, ActionDispatcher actionDispatcher) {
            Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
            Intrinsics.checkNotNullParameter(actionDispatcher, "actionDispatcher");
            return new ParentReferences(stateProvider, actionDispatcher);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParentReferences)) {
                return false;
            }
            ParentReferences parentReferences = (ParentReferences) other;
            return Intrinsics.areEqual(this.stateProvider, parentReferences.stateProvider) && Intrinsics.areEqual(this.actionDispatcher, parentReferences.actionDispatcher);
        }

        public final ActionDispatcher getActionDispatcher() {
            return this.actionDispatcher;
        }

        public final StateProvider getStateProvider() {
            return this.stateProvider;
        }

        public int hashCode() {
            return (this.stateProvider.hashCode() * 31) + this.actionDispatcher.hashCode();
        }

        public String toString() {
            return "ParentReferences(stateProvider=" + this.stateProvider + ", actionDispatcher=" + this.actionDispatcher + ")";
        }
    }

    public final ParentReferences get(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.references.get(id2);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.references.clear();
    }

    public final void put(String id2, StateProvider stateProvider, ActionDispatcher actionDispatcher) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(actionDispatcher, "actionDispatcher");
        this.references.put(id2, new ParentReferences(stateProvider, actionDispatcher));
    }

    public final void remove(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.references.remove(id2);
    }
}
