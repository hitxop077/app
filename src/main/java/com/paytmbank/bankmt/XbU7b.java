package com.paytmbank.bankmt;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/paytmbank/bankmt/XbU7b;", "Landroidx/fragment/app/VVpVRy;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/bankmt/A;", "njNibPNp", "Lcom/paytmbank/bankmt/A;", "viewBinding", "Lkotlin/Function0;", "vo5p9AUA", "Lkotlin/jvm/functions/Function0;", "getOnPayAuthorised", "()Lkotlin/jvm/functions/Function0;", "k1LND7E1", "(Lkotlin/jvm/functions/Function0;)V", "onPayAuthorised", "gmzPK", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends androidx.fragment.app.VVpVRy {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public A viewBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Function0 onPayAuthorised;

    public static final void fNlKEW8(XbU7b xbU7b, View view) {
        Function0 function0 = xbU7b.onPayAuthorised;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void a() {
        A a10 = this.viewBinding;
        if (a10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            a10 = null;
        }
        a10.f899a.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.bankmt.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.fNlKEW8(this.njNibPNp, view);
            }
        });
    }

    public final void k1LND7E1(Function0 function0) {
        this.onPayAuthorised = function0;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewBinding = A.a(inflater);
        setCancelable(false);
        A a10 = this.viewBinding;
        if (a10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            a10 = null;
        }
        View root = a10.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a();
    }
}
