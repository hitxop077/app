package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.node.Kuh1mAB7;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/ui/input/nestedscroll/LNd998w;", "Landroidx/compose/ui/input/nestedscroll/MY3jR;", "connection", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "dispatcher", "<init>", "(Landroidx/compose/ui/input/nestedscroll/MY3jR;Landroidx/compose/ui/input/nestedscroll/AAnYcst;)V", "q1ORKN", "()Landroidx/compose/ui/input/nestedscroll/LNd998w;", "node", "", "uTIfLNK0", "(Landroidx/compose/ui/input/nestedscroll/LNd998w;)V", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/ui/input/nestedscroll/MY3jR;", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/MY3jR;", "ivfTYNl", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "getDispatcher", "()Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class NestedScrollElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final AAnYcst dispatcher;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final MY3jR connection;

    public NestedScrollElement(MY3jR mY3jR, AAnYcst aAnYcst) {
        this.connection = mY3jR;
        this.dispatcher = aAnYcst;
    }

    public boolean equals(Object other) {
        if (!(other instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) other;
        return Intrinsics.areEqual(nestedScrollElement.connection, this.connection) && Intrinsics.areEqual(nestedScrollElement.dispatcher, this.dispatcher);
    }

    public int hashCode() {
        int iHashCode = this.connection.hashCode() * 31;
        AAnYcst aAnYcst = this.dispatcher;
        return iHashCode + (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public LNd998w zDWsfFRp() {
        return new LNd998w(this.connection, this.dispatcher);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(LNd998w node) {
        node.j7Fl83(this.connection, this.dispatcher);
    }
}
