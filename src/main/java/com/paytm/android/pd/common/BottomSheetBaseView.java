package com.paytm.android.pd.common;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import g13xi.W7Cnq5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p760z3.Bv3FS;
import p760z3.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0006H$¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010\u0005J\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010*\u001a\u00020%8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u0010/\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u001cR\"\u00101\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u001cR$\u00109\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/paytm/android/pd/common/BottomSheetBaseView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getHeightMethod", "()I", "height", "", "setPeekHeight", "(I)V", "", "rjljd6i", "()Z", "", "dUI84", "()F", "eszJ2B0a", "ivfTYNl", "eLbhX59K", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "getBottomSheetBehaviour", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "isCancelable", "setCancelable", "(Z)V", "zPJpxWz", "()V", "aXYSYCVY", "zDWsfFRp", "v", "autoCalculatePeekHeight", "oZ7qYn", "(Landroid/view/View;Z)V", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "njNibPNp", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "getMBottomSheetDialog", "()Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "mBottomSheetDialog", "vo5p9AUA", "Z", "osx7Pl0E", "setExpandable", "isExpandable", "gmzPK", "isExpanded", "setExpanded", "zYD7SXW6", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "mView", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BottomSheetBaseView extends FrameLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isExpanded;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final BottomSheetDialog mBottomSheetDialog;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isExpandable;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public View mView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View vo5p9AUA;

        public AAnYcst(View view) {
            this.vo5p9AUA = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BottomSheetBaseView.this.setPeekHeight(this.vo5p9AUA.getHeight());
            ViewGroup.LayoutParams layoutParams = this.vo5p9AUA.findViewById(Bv3FS.container).getLayoutParams();
            layoutParams.height = BottomSheetBaseView.this.getHeightMethod();
            this.vo5p9AUA.setLayoutParams(layoutParams);
            this.vo5p9AUA.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetBehavior aXYSYCVY;

        public MY3jR(BottomSheetBehavior bottomSheetBehavior) {
            this.aXYSYCVY = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (!BottomSheetBaseView.this.getIsExpandable() && i10 == 1) {
                this.aXYSYCVY.setState(4);
                BottomSheetBaseView.this.setExpanded(false);
            } else if (i10 == 5) {
                BottomSheetBaseView.this.aXYSYCVY();
                BottomSheetBaseView.this.setExpanded(false);
            } else if (i10 == 3) {
                BottomSheetBaseView.this.setExpanded(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetBaseView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBottomSheetDialog = new BottomSheetDialog(context, Gyx10a.DiscoveryBottomSheetDialogThemeNoFloating);
        this.isExpandable = true;
        zDWsfFRp(context);
    }

    public final void aXYSYCVY() {
        this.mBottomSheetDialog.dismiss();
    }

    public float dUI84() {
        return 100.0f;
    }

    public abstract int eLbhX59K();

    public boolean eszJ2B0a() {
        return false;
    }

    public final BottomSheetBehavior<View> getBottomSheetBehaviour() {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            return BottomSheetBehavior.from(view);
        }
        return null;
    }

    public int getHeightMethod() {
        DisplayMetrics displayMetrics;
        if (rjljd6i()) {
            return -2;
        }
        Resources system = Resources.getSystem();
        return (int) (((system == null || (displayMetrics = system.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.heightPixels) * (dUI84() / 100.0f));
    }

    public final BottomSheetDialog getMBottomSheetDialog() {
        return this.mBottomSheetDialog;
    }

    public final View getMView() {
        return this.mView;
    }

    public boolean ivfTYNl() {
        return true;
    }

    public final void oZ7qYn(View v10, boolean autoCalculatePeekHeight) {
        if (autoCalculatePeekHeight) {
            v10.getViewTreeObserver().addOnGlobalLayoutListener(new AAnYcst(v10));
            return;
        }
        ViewGroup.LayoutParams layoutParams = v10.findViewById(Bv3FS.container).getLayoutParams();
        layoutParams.height = getHeightMethod();
        v10.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final boolean getIsExpandable() {
        return this.isExpandable;
    }

    public boolean rjljd6i() {
        return false;
    }

    public final void setCancelable(boolean isCancelable) {
        this.mBottomSheetDialog.setCancelable(isCancelable);
    }

    public final void setExpandable(boolean z10) {
        this.isExpandable = z10;
    }

    public final void setExpanded(boolean z10) {
        this.isExpanded = z10;
    }

    public final void setMView(View view) {
        this.mView = view;
    }

    public final void setPeekHeight(int height) {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            BottomSheetBehavior.from(view).setPeekHeight(height);
        }
    }

    public final void zDWsfFRp(Context context) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewInflate = View.inflate(context, eLbhX59K(), this);
        this.mView = viewInflate;
        if (ivfTYNl()) {
            Intrinsics.checkNotNull(viewInflate);
            oZ7qYn(viewInflate, eszJ2B0a());
            this.mBottomSheetDialog.setContentView(this);
            Window window = this.mBottomSheetDialog.getWindow();
            if (window != null && (viewFindViewById2 = window.findViewById(W7Cnq5.design_bottom_sheet)) != null) {
                viewFindViewById2.setBackgroundResource(R.color.transparent);
            }
        } else {
            int heightMethod = getHeightMethod();
            ViewGroup.LayoutParams layoutParams = viewInflate.findViewById(Bv3FS.container).getLayoutParams();
            layoutParams.height = heightMethod;
            viewInflate.setLayoutParams(layoutParams);
            this.mBottomSheetDialog.setContentView(this);
            Window window2 = this.mBottomSheetDialog.getWindow();
            if (window2 != null && (viewFindViewById = window2.findViewById(W7Cnq5.design_bottom_sheet)) != null) {
                viewFindViewById.setBackgroundResource(R.color.transparent);
            }
            setPeekHeight(heightMethod);
        }
        BottomSheetBehavior<View> bottomSheetBehaviour = getBottomSheetBehaviour();
        if (bottomSheetBehaviour != null) {
            bottomSheetBehaviour.setBottomSheetCallback(new MY3jR(bottomSheetBehaviour));
        }
    }

    public final void zPJpxWz() {
        this.mBottomSheetDialog.show();
    }
}
