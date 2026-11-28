package net.one97.storefront.client.internal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lnet/one97/storefront/client/internal/Task;", "", SFConstants.VIEW, "obj", "Ljava/lang/Runnable;", "priority", "Lnet/one97/storefront/client/internal/AdapterUpdatePriority;", "preRunCallback", "pos", "", "shouldExecute", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Runnable;Lnet/one97/storefront/client/internal/AdapterUpdatePriority;Ljava/lang/Runnable;Ljava/lang/Integer;Z)V", "getView", "()Ljava/lang/Object;", "getObj", "()Ljava/lang/Runnable;", "getPriority", "()Lnet/one97/storefront/client/internal/AdapterUpdatePriority;", "getPreRunCallback", "getPos", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShouldExecute", "()Z", "setShouldExecute", "(Z)V", "toString", "", "hashCode", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Task {
    public static final int $stable = 8;
    private final Runnable obj;
    private final Integer pos;
    private final Runnable preRunCallback;
    private final AdapterUpdatePriority priority;
    private boolean shouldExecute;
    private final Object view;

    public Task(Object obj, Runnable obj2, AdapterUpdatePriority priority, Runnable runnable, Integer num, boolean z10) {
        Intrinsics.checkNotNullParameter(obj2, "obj");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.view = obj;
        this.obj = obj2;
        this.priority = priority;
        this.preRunCallback = runnable;
        this.pos = num;
        this.shouldExecute = z10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Task.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type net.one97.storefront.client.internal.Task");
        return Intrinsics.areEqual(this.view, ((Task) other).view);
    }

    public final Runnable getObj() {
        return this.obj;
    }

    public final Integer getPos() {
        return this.pos;
    }

    public final Runnable getPreRunCallback() {
        return this.preRunCallback;
    }

    public final AdapterUpdatePriority getPriority() {
        return this.priority;
    }

    public final boolean getShouldExecute() {
        return this.shouldExecute;
    }

    public final Object getView() {
        return this.view;
    }

    public int hashCode() {
        Object obj = this.view;
        return obj instanceof View ? Objects.hash(((View) obj).getType(), ((View) this.view).getId()) : super.hashCode();
    }

    public final void setShouldExecute(boolean z10) {
        this.shouldExecute = z10;
    }

    public String toString() {
        return this.priority.toString();
    }

    public /* synthetic */ Task(Object obj, Runnable runnable, AdapterUpdatePriority adapterUpdatePriority, Runnable runnable2, Integer num, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, runnable, adapterUpdatePriority, (i10 & 8) != 0 ? null : runnable2, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? true : z10);
    }
}
