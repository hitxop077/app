package com.paytm.android.chat.bottomsheet;

import M2.H8UuVVi;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.chat.view.MenuItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p372m3.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/paytm/android/chat/bottomsheet/MenuItemBottomSheet;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", "Lcom/paytm/android/chat/view/MenuItem;", "list", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "height", "", "setPeekHeight", "(I)V", "Lm3/N1vNRFSd;", "listener", "setClickListener", "(Lm3/N1vNRFSd;)V", "eszJ2B0a", "()V", "njNibPNp", "Ljava/util/List;", "getList", "()Ljava/util/List;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "vo5p9AUA", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "mBottomSheetDialog", "LM2/H8UuVVi;", "gmzPK", "LM2/H8UuVVi;", "binding", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MenuItemBottomSheet extends FrameLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final H8UuVVi binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final List list;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final BottomSheetDialog mBottomSheetDialog;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemBottomSheet(Context context, List list) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        this.mBottomSheetDialog = bottomSheetDialog;
        H8UuVVi h8UuVViELbhX59K = H8UuVVi.eLbhX59K(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(h8UuVViELbhX59K, "inflate(...)");
        this.binding = h8UuVViELbhX59K;
        h8UuVViELbhX59K.gmzPK.eszJ2B0a(list);
        bottomSheetDialog.setContentView(this);
        Object parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(getResources().getColor(R.color.transparent));
        Object parent2 = getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.transparent)));
    }

    private final void setPeekHeight(int height) {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            BottomSheetBehavior.from(view).setPeekHeight(height);
        }
    }

    public final void eszJ2B0a() {
        this.mBottomSheetDialog.show();
    }

    public final List<MenuItem> getList() {
        return this.list;
    }

    public final void setClickListener(N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.gmzPK.setClickListener(listener);
    }
}
