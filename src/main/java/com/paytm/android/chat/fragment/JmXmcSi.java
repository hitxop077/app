package com.paytm.android.chat.fragment;

import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import com.paytm.android.chat.LksRT6;
import com.paytm.utility.RoboTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/paytm/android/chat/fragment/JmXmcSi;", "Lsd/GU39Hcg;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "Lcom/paytm/android/chat/fragment/Jg4Z0Io9;", "njNibPNp", "Lcom/paytm/android/chat/fragment/Jg4Z0Io9;", "listener", "vo5p9AUA", "Landroid/view/View;", "rootView", "LM2/Bv3FS;", "gmzPK", "Ll3/AAnYcst;", "lF33E", "()LM2/Bv3FS;", "binding", "zYD7SXW6", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JmXmcSi extends p562sd.GU39Hcg {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p341l3.AAnYcst binding = p341l3.LNd998w.eLbhX59K(this, AAnYcst.INSTANCE);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Jg4Z0Io9 listener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View rootView;
    public static final /* synthetic */ KProperty[] xINpNt2d = {Reflection.property1(new PropertyReference1Impl(JmXmcSi.class, "binding", "getBinding()Lcom/paytm/android/chat/databinding/ChatDialogMarkAsReadBinding;", 0))};

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1, M2.Bv3FS.class, "bind", "bind(Landroid/view/View;)Lcom/paytm/android/chat/databinding/ChatDialogMarkAsReadBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.Bv3FS invoke(View p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.Bv3FS.eszJ2B0a(p10);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.fragment.JmXmcSi$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JmXmcSi eszJ2B0a(Jg4Z0Io9 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            JmXmcSi jmXmcSi = new JmXmcSi();
            jmXmcSi.listener = listener;
            return jmXmcSi;
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(JmXmcSi jmXmcSi, View view) {
        CheckBox checkBox;
        jmXmcSi.dismiss();
        Jg4Z0Io9 jg4Z0Io9 = jmXmcSi.listener;
        if (jg4Z0Io9 != null) {
            M2.Bv3FS bv3FSLF33E = jmXmcSi.lF33E();
            jg4Z0Io9.eszJ2B0a((bv3FSLF33E == null || (checkBox = bv3FSLF33E.zYD7SXW6) == null) ? false : checkBox.isChecked());
        }
    }

    public static final void wPmIc(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public final M2.Bv3FS lF33E() {
        return (M2.Bv3FS) this.binding.getValue(this, xINpNt2d[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.requestFeature(1);
        }
        View viewInflate = inflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_dialog_mark_as_read, container, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.rootView = null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        int iAXYSYCVY = Resources.getSystem().getDisplayMetrics().widthPixels - 100;
        if (iAXYSYCVY <= 0) {
            iAXYSYCVY = com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(350.0f);
        }
        window.setLayout(iAXYSYCVY, -2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        RoboTextView roboTextView;
        RoboTextView roboTextView2;
        CheckBox checkBox;
        CheckBox checkBox2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        M2.Bv3FS bv3FSLF33E = lF33E();
        if (bv3FSLF33E != null && (checkBox2 = bv3FSLF33E.zYD7SXW6) != null) {
            checkBox2.setTypeface(Typeface.create("sans-serif-medium", 0));
        }
        M2.Bv3FS bv3FSLF33E2 = lF33E();
        if (bv3FSLF33E2 != null && (checkBox = bv3FSLF33E2.zYD7SXW6) != null) {
            checkBox.setContentDescription(getString(LksRT6.chat_dont_show_this_again));
        }
        M2.Bv3FS bv3FSLF33E3 = lF33E();
        if (bv3FSLF33E3 != null && (roboTextView2 = bv3FSLF33E3.gmzPK) != null) {
            roboTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    JmXmcSi.wPmIc(this.njNibPNp, view2);
                }
            });
        }
        M2.Bv3FS bv3FSLF33E4 = lF33E();
        if (bv3FSLF33E4 == null || (roboTextView = bv3FSLF33E4.vo5p9AUA) == null) {
            return;
        }
        roboTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.fragment.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                JmXmcSi.dxmdhl6(this.njNibPNp, view2);
            }
        });
    }
}
