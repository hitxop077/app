package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.O5Z56VT6;
import androidx.compose.ui.node.PNhZ1c;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.CkUmZ9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004BI\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BK\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b+\u0010,\"\u0004\b-\u0010.RB\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105RB\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105RB\u0010>\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u00103\"\u0004\b=\u00105R\u0014\u0010A\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Landroid/view/View;", "T", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/platform/CkUmZ9;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/O5Z56VT6;", "parentContext", "typedView", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "dispatcher", "Landroidx/compose/runtime/saveable/W7Cnq5;", "saveStateRegistry", "", "compositeKeyHash", "Landroidx/compose/ui/node/PNhZ1c;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/O5Z56VT6;Landroid/view/View;Landroidx/compose/ui/input/nestedscroll/AAnYcst;Landroidx/compose/runtime/saveable/W7Cnq5;ILandroidx/compose/ui/node/PNhZ1c;)V", "Lkotlin/Function1;", "factory", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/O5Z56VT6;Landroidx/compose/runtime/saveable/W7Cnq5;ILandroidx/compose/ui/node/PNhZ1c;)V", "", "rtsRj", "()V", "oyaOvpOs", "jac3rpKK", "Landroid/view/View;", "egwiL", "Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "getDispatcher", "()Landroidx/compose/ui/input/nestedscroll/AAnYcst;", "hPPIn", "Landroidx/compose/runtime/saveable/W7Cnq5;", "tEbMphw", "I", "", "vzUOf", "Ljava/lang/String;", "saveStateKey", "Landroidx/compose/runtime/saveable/W7Cnq5$MY3jR;", "value", "tsE7SX", "Landroidx/compose/runtime/saveable/W7Cnq5$MY3jR;", "setSavableRegistryEntry", "(Landroidx/compose/runtime/saveable/W7Cnq5$MY3jR;)V", "savableRegistryEntry", "rNBr2J6", "Lkotlin/jvm/functions/Function1;", "getUpdateBlock", "()Lkotlin/jvm/functions/Function1;", "setUpdateBlock", "(Lkotlin/jvm/functions/Function1;)V", "updateBlock", "gWHlGdCk", "getResetBlock", "setResetBlock", "resetBlock", "mmRtg", "getReleaseBlock", "setReleaseBlock", "releaseBlock", "getViewRoot", "()Landroid/view/View;", "viewRoot", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder implements CkUmZ9 {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final androidx.compose.ui.input.nestedscroll.AAnYcst dispatcher;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public Function1 resetBlock;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final androidx.compose.runtime.saveable.W7Cnq5 saveStateRegistry;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final View typedView;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public Function1 releaseBlock;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public Function1 updateBlock;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final int compositeKeyHash;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public androidx.compose.runtime.saveable.W7Cnq5.MY3jR savableRegistryEntry;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final String saveStateKey;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ ViewFactoryHolder<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.this$0 = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m278invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m278invoke() {
            this.this$0.getReleaseBlock().invoke(this.this$0.typedView);
            this.this$0.oyaOvpOs();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ ViewFactoryHolder<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.this$0 = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m279invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m279invoke() {
            this.this$0.getUpdateBlock().invoke(this.this$0.typedView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ ViewFactoryHolder<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.this$0 = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.this$0.typedView.saveHierarchyState(sparseArray);
            return sparseArray;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ViewFactoryHolder<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.this$0 = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m280invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m280invoke() {
            this.this$0.getResetBlock().invoke(this.this$0.typedView);
        }
    }

    public /* synthetic */ ViewFactoryHolder(Context context, O5Z56VT6 o5z56vt6, View view, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst, androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5, int i10, PNhZ1c pNhZ1c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : o5z56vt6, view, (i11 & 8) != 0 ? new androidx.compose.ui.input.nestedscroll.AAnYcst() : aAnYcst, w7Cnq5, i10, pNhZ1c);
    }

    private final void setSavableRegistryEntry(androidx.compose.runtime.saveable.W7Cnq5.MY3jR mY3jR) {
        androidx.compose.runtime.saveable.W7Cnq5.MY3jR mY3jR2 = this.savableRegistryEntry;
        if (mY3jR2 != null) {
            mY3jR2.eszJ2B0a();
        }
        this.savableRegistryEntry = mY3jR;
    }

    public final androidx.compose.ui.input.nestedscroll.AAnYcst getDispatcher() {
        return this.dispatcher;
    }

    public final Function1<T, Unit> getReleaseBlock() {
        return this.releaseBlock;
    }

    public final Function1<T, Unit> getResetBlock() {
        return this.resetBlock;
    }

    @Override // androidx.compose.ui.platform.CkUmZ9
    public /* bridge */ /* synthetic */ AbstractComposeView getSubCompositionView() {
        return super.getSubCompositionView();
    }

    public final Function1<T, Unit> getUpdateBlock() {
        return this.updateBlock;
    }

    public final void oyaOvpOs() {
        setSavableRegistryEntry(null);
    }

    public final void rtsRj() {
        androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5 = this.saveStateRegistry;
        if (w7Cnq5 != null) {
            setSavableRegistryEntry(w7Cnq5.aXYSYCVY(this.saveStateKey, new MY3jR(this)));
        }
    }

    public final void setReleaseBlock(Function1<? super T, Unit> function1) {
        this.releaseBlock = function1;
        setRelease(new AAnYcst(this));
    }

    public final void setResetBlock(Function1<? super T, Unit> function1) {
        this.resetBlock = function1;
        setReset(new RFQ3AA8(this));
    }

    public final void setUpdateBlock(Function1<? super T, Unit> function1) {
        this.updateBlock = function1;
        setUpdate(new LNd998w(this));
    }

    public ViewFactoryHolder(Context context, O5Z56VT6 o5z56vt6, View view, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst, androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5, int i10, PNhZ1c pNhZ1c) {
        super(context, o5z56vt6, i10, aAnYcst, view, pNhZ1c);
        this.typedView = view;
        this.dispatcher = aAnYcst;
        this.saveStateRegistry = w7Cnq5;
        this.compositeKeyHash = i10;
        setClipChildren(false);
        String strValueOf = String.valueOf(i10);
        this.saveStateKey = strValueOf;
        Object objOsx7Pl0E = w7Cnq5 != null ? w7Cnq5.osx7Pl0E(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objOsx7Pl0E instanceof SparseArray ? (SparseArray) objOsx7Pl0E : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        rtsRj();
        this.updateBlock = androidx.compose.ui.viewinterop.LNd998w.ivfTYNl();
        this.resetBlock = androidx.compose.ui.viewinterop.LNd998w.ivfTYNl();
        this.releaseBlock = androidx.compose.ui.viewinterop.LNd998w.ivfTYNl();
    }

    public ViewFactoryHolder(Context context, Function1 function1, O5Z56VT6 o5z56vt6, androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5, int i10, PNhZ1c pNhZ1c) {
        this(context, o5z56vt6, (View) function1.invoke(context), null, w7Cnq5, i10, pNhZ1c, 8, null);
    }

    @Override // androidx.compose.ui.platform.CkUmZ9
    public View getViewRoot() {
        return this;
    }
}
