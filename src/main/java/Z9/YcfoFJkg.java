package Z9;

import android.app.AlertDialog;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcfoFJkg implements View.OnAttachStateChangeListener {
    public final /* synthetic */ Ref.BooleanRef gmzPK;
    public final /* synthetic */ Ref.BooleanRef njNibPNp;
    public final /* synthetic */ Ic4QO vo5p9AUA;
    public final /* synthetic */ AlertDialog zYD7SXW6;

    public YcfoFJkg(Ref.BooleanRef booleanRef, Ic4QO ic4QO, Ref.BooleanRef booleanRef2, AlertDialog alertDialog) {
        this.njNibPNp = booleanRef;
        this.vo5p9AUA = ic4QO;
        this.gmzPK = booleanRef2;
        this.zYD7SXW6 = alertDialog;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        v10.setAccessibilityDelegate(new QtOdFx9(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        v10.setAccessibilityDelegate(null);
        this.njNibPNp.element = false;
    }
}
