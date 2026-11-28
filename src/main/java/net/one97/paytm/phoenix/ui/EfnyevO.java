package net.one97.paytm.phoenix.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0003R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00105\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u00104R\u001b\u0010;\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u00104R\u001d\u0010>\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u00104R\u001d\u0010A\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u00104R\u001b\u0010E\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\bG\u0010DR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010*\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lnet/one97/paytm/phoenix/ui/EfnyevO;", "Lsd/GU39Hcg;", "<init>", "()V", "", "ii763sXT", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "isChecked", "l67YuttP", "(Z)V", "oTNo2", "verQq", "", "margin", "", "sxFvHXY", "(F)I", "onResume", "onDestroy", "onPause", "LLi/W7Cnq5;", "njNibPNp", "LLi/W7Cnq5;", "binding", "", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "gmzPK", "Lkotlin/Lazy;", "k5jtefQd", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "Lnet/one97/paytm/phoenix/analytics/Lx1jI;", "zYD7SXW6", "Lnet/one97/paytm/phoenix/analytics/Lx1jI;", "phoenixPulseDataforDomainControl", "xINpNt2d", "cHqesYC", "()Ljava/lang/String;", "appName", "fdmP9GD", "xdu68", "appCategory", "vskcqLTQ", "bPMWP", "appUniqueId", "pz7TsV", "y2LsG", "appType", "dNE3s", "getUrl", "url", "i2VlO", "dtqdTx", "()Z", "isPushWindow", "zigsCJW", "zHXKq7", "isUrlScheme", "Lnet/one97/paytm/phoenix/util/ContainerType;", "ca3iT", "Lnet/one97/paytm/phoenix/util/ContainerType;", "containerType", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "bBHqyf", "rVUZ0kT", "()Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "data", "xnFvJEz", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EfnyevO extends p562sd.GU39Hcg {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ContainerType containerType;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.W7Cnq5 binding;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag = EfnyevO.class.getSimpleName() + "Url Redirection";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.PI2oT3rO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.iQdQxA(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final net.one97.paytm.phoenix.analytics.Lx1jI phoenixPulseDataforDomainControl = new net.one97.paytm.phoenix.analytics.Lx1jI();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy appName = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.IGmZk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.eKMa02P(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy appCategory = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.FtzTzIH2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.kizXFy(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy appUniqueId = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.HUx1xD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.awwDYus(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy appType = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.HTDmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.nZA6mbkU(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy url = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.GJpNs6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.b2Rm3GCi(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy isPushWindow = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.HUwff
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(EfnyevO.aDAs2Wj(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy isUrlScheme = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.LzHtV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(EfnyevO.wfoNLtWI(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy data = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.ANa7XE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EfnyevO.eYV4OT(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.EfnyevO$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EfnyevO eszJ2B0a(String appName, String appCategory, String appUniqueId, String str, String str2, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appCategory, "appCategory");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            EfnyevO efnyevO = new EfnyevO();
            Bundle bundle = new Bundle();
            bundle.putString("app_name", appName);
            bundle.putString("category", appCategory);
            bundle.putString("appUniqueId", appUniqueId);
            bundle.putString("appType", str);
            bundle.putString("url", str2);
            bundle.putBoolean("isPushWindow", z10);
            bundle.putBoolean("isUrlScheme", z11);
            efnyevO.setArguments(bundle);
            return efnyevO;
        }

        public Companion() {
        }
    }

    public static final boolean aDAs2Wj(EfnyevO efnyevO) {
        Bundle arguments = efnyevO.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isPushWindow");
        }
        return false;
    }

    public static final String awwDYus(EfnyevO efnyevO) {
        String string;
        Bundle arguments = efnyevO.getArguments();
        return (arguments == null || (string = arguments.getString("appUniqueId")) == null) ? "" : string;
    }

    public static final String b2Rm3GCi(EfnyevO efnyevO) {
        Bundle arguments = efnyevO.getArguments();
        if (arguments != null) {
            return arguments.getString("url");
        }
        return null;
    }

    private final String bPMWP() {
        return (String) this.appUniqueId.getValue();
    }

    private final String cHqesYC() {
        return (String) this.appName.getValue();
    }

    public static final String eKMa02P(EfnyevO efnyevO) {
        String string;
        Bundle arguments = efnyevO.getArguments();
        return (arguments == null || (string = arguments.getString("app_name")) == null) ? "" : string;
    }

    public static final void eLTtT(EfnyevO efnyevO, View view) {
        efnyevO.oTNo2();
    }

    public static final net.one97.paytm.phoenix.analytics.W7Cnq5 eYV4OT(EfnyevO efnyevO) {
        return efnyevO.phoenixPulseDataforDomainControl.eszJ2B0a(efnyevO.cHqesYC(), efnyevO.xdu68(), efnyevO.y2LsG(), efnyevO.getUrl(), efnyevO.bPMWP(), efnyevO.containerType);
    }

    public static final void egPsQi(EfnyevO efnyevO, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        efnyevO.l67YuttP(z10);
    }

    private final String getUrl() {
        return (String) this.url.getValue();
    }

    public static final PhoenixViewModel iQdQxA(EfnyevO efnyevO) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(efnyevO));
    }

    private final void ii763sXT() {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "appUniqueID: " + bPMWP());
        Li.W7Cnq5 w7Cnq5 = null;
        if (dtqdTx()) {
            Li.W7Cnq5 w7Cnq6 = this.binding;
            if (w7Cnq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq6 = null;
            }
            w7Cnq6.xINpNt2d.setVisibility(0);
            w7Cnq6.vo5p9AUA.setVisibility(0);
            w7Cnq6.xINpNt2d.setText(getString(net.one97.paytm.phoenix.XR9Xco.phoenix_domain_control_dialog_file_extension_text));
            w7Cnq6.vo5p9AUA.setText(getString(net.one97.paytm.phoenix.XR9Xco.ok_revoke_consent));
            Li.W7Cnq5 w7Cnq7 = this.binding;
            if (w7Cnq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq7 = null;
            }
            w7Cnq7.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.MCUSO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EfnyevO.ujRx4Hw0(this.njNibPNp, view);
                }
            });
            Li.W7Cnq5 w7Cnq8 = this.binding;
            if (w7Cnq8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq8 = null;
            }
            ViewGroup.LayoutParams layoutParams = w7Cnq8.zYD7SXW6.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            int iSxFvHXY = sxFvHXY(20.0f);
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, iSxFvHXY, 0, 0);
            }
            Li.W7Cnq5 w7Cnq9 = this.binding;
            if (w7Cnq9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                w7Cnq5 = w7Cnq9;
            }
            w7Cnq5.zYD7SXW6.setLayoutParams(layoutParams2);
            return;
        }
        if (!zHXKq7()) {
            Li.W7Cnq5 w7Cnq10 = this.binding;
            if (w7Cnq10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq10 = null;
            }
            w7Cnq10.gmzPK.setVisibility(0);
        }
        Li.W7Cnq5 w7Cnq11 = this.binding;
        if (w7Cnq11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq11 = null;
        }
        w7Cnq11.xINpNt2d.setVisibility(0);
        w7Cnq11.vo5p9AUA.setVisibility(0);
        w7Cnq11.zYD7SXW6.setVisibility(0);
        w7Cnq11.xINpNt2d.setText(getString(net.one97.paytm.phoenix.XR9Xco.phoenix_domain_control_dialog_text));
        w7Cnq11.vo5p9AUA.setText(getString(net.one97.paytm.phoenix.XR9Xco.phoenix_allow_text));
        Li.W7Cnq5 w7Cnq12 = this.binding;
        if (w7Cnq12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq12 = null;
        }
        w7Cnq12.gmzPK.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.phoenix.ui.CpUzy
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                EfnyevO.egPsQi(this.njNibPNp, compoundButton, z10);
            }
        });
        Li.W7Cnq5 w7Cnq13 = this.binding;
        if (w7Cnq13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq13 = null;
        }
        w7Cnq13.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.IvVqPzQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EfnyevO.eLTtT(this.njNibPNp, view);
            }
        });
        Li.W7Cnq5 w7Cnq14 = this.binding;
        if (w7Cnq14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq5 = w7Cnq14;
        }
        w7Cnq5.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.IDClkQ0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EfnyevO.xUx1Ru(this.njNibPNp, view);
            }
        });
    }

    private final PhoenixViewModel k5jtefQd() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final String kizXFy(EfnyevO efnyevO) {
        String string;
        Bundle arguments = efnyevO.getArguments();
        return (arguments == null || (string = arguments.getString("category")) == null) ? "" : string;
    }

    public static final String nZA6mbkU(EfnyevO efnyevO) {
        Bundle arguments = efnyevO.getArguments();
        if (arguments != null) {
            return arguments.getString("appType");
        }
        return null;
    }

    public static final void ujRx4Hw0(EfnyevO efnyevO, View view) {
        efnyevO.k5jtefQd().finishActivity(true);
        Si.MY3jR.aXYSYCVY(efnyevO.getDialog(), efnyevO.getActivity());
    }

    public static final boolean wfoNLtWI(EfnyevO efnyevO) {
        Bundle arguments = efnyevO.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isUrlScheme");
        }
        return false;
    }

    public static final void xUx1Ru(EfnyevO efnyevO, View view) {
        efnyevO.verQq();
    }

    public final boolean dtqdTx() {
        return ((Boolean) this.isPushWindow.getValue()).booleanValue();
    }

    public final void l67YuttP(boolean isChecked) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "setOnCheckedChangeListener isChecked: " + isChecked);
        if (isChecked) {
            net.one97.paytm.phoenix.util.ZQB7k.MY3jR mY3jR = net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a;
            mY3jR.q1ORKN(bPMWP(), "1:0", mY3jR.eLbhX59K());
        } else {
            net.one97.paytm.phoenix.util.ZQB7k.MY3jR mY3jR2 = net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a;
            mY3jR2.osx7Pl0E(bPMWP(), mY3jR2.eLbhX59K());
        }
    }

    public final void oTNo2() {
        k5jtefQd().okButtonClicked(getUrl());
        if (zHXKq7()) {
            net.one97.paytm.phoenix.analytics.Lx1jI lx1jI = this.phoenixPulseDataforDomainControl;
            lx1jI.oZ7qYn(lx1jI.zDWsfFRp(), "", rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
        } else {
            Li.W7Cnq5 w7Cnq5 = this.binding;
            if (w7Cnq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq5 = null;
            }
            if (w7Cnq5.gmzPK.isChecked()) {
                net.one97.paytm.phoenix.analytics.Lx1jI lx1jI2 = this.phoenixPulseDataforDomainControl;
                lx1jI2.oZ7qYn(lx1jI2.zDWsfFRp(), this.phoenixPulseDataforDomainControl.eLbhX59K(), rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
            } else {
                net.one97.paytm.phoenix.analytics.Lx1jI lx1jI3 = this.phoenixPulseDataforDomainControl;
                lx1jI3.oZ7qYn(lx1jI3.zDWsfFRp(), this.phoenixPulseDataforDomainControl.aXYSYCVY(), rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
            }
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onCreateView");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Li.W7Cnq5 w7Cnq5ELbhX59K = Li.W7Cnq5.eLbhX59K(inflater.cloneInContext(net.one97.paytm.phoenix.util.AL02fFI.eszJ2B0a(contextRequireContext, Uc.AAnYcst.osx7Pl0E(contextRequireContext2))), container, false);
        this.binding = w7Cnq5ELbhX59K;
        if (w7Cnq5ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5ELbhX59K = null;
        }
        return w7Cnq5ELbhX59K.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onDestroy");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onPause");
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onResume");
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onViewCreated");
        this.containerType = k5jtefQd().getPhoenixContainerData().aNB31q();
        ii763sXT();
    }

    public final net.one97.paytm.phoenix.analytics.W7Cnq5 rVUZ0kT() {
        return (net.one97.paytm.phoenix.analytics.W7Cnq5) this.data.getValue();
    }

    public final int sxFvHXY(float margin) {
        FragmentActivity activity = getActivity();
        Resources resources = activity != null ? activity.getResources() : null;
        return (int) TypedValue.applyDimension(1, margin, resources != null ? resources.getDisplayMetrics() : null);
    }

    public final void verQq() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = this.logTag;
        Li.W7Cnq5 w7Cnq5 = this.binding;
        Li.W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        ycaGN.eszJ2B0a(str, "cancel text click isChecked: " + w7Cnq5.gmzPK.isChecked());
        if (zHXKq7()) {
            net.one97.paytm.phoenix.analytics.Lx1jI lx1jI = this.phoenixPulseDataforDomainControl;
            lx1jI.oZ7qYn(lx1jI.ivfTYNl(), "", rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
            Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
            return;
        }
        Li.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq7 = null;
        }
        if (w7Cnq7.gmzPK.isChecked()) {
            net.one97.paytm.phoenix.util.ZQB7k.MY3jR mY3jR = net.one97.paytm.phoenix.util.ZQB7k.eszJ2B0a;
            mY3jR.q1ORKN(bPMWP(), "1:1", mY3jR.eLbhX59K());
            net.one97.paytm.phoenix.analytics.Lx1jI lx1jI2 = this.phoenixPulseDataforDomainControl;
            lx1jI2.oZ7qYn(lx1jI2.dUI84(), this.phoenixPulseDataforDomainControl.eLbhX59K(), rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
        } else {
            Li.W7Cnq5 w7Cnq8 = this.binding;
            if (w7Cnq8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                w7Cnq6 = w7Cnq8;
            }
            if (!w7Cnq6.gmzPK.isChecked()) {
                net.one97.paytm.phoenix.analytics.Lx1jI lx1jI3 = this.phoenixPulseDataforDomainControl;
                lx1jI3.oZ7qYn(lx1jI3.dUI84(), this.phoenixPulseDataforDomainControl.aXYSYCVY(), rVUZ0kT(), k5jtefQd().getPhoenixContainerAnalytics$phoenix_release());
            }
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    public final String xdu68() {
        return (String) this.appCategory.getValue();
    }

    public final String y2LsG() {
        return (String) this.appType.getValue();
    }

    public final boolean zHXKq7() {
        return ((Boolean) this.isUrlScheme.getValue()).booleanValue();
    }
}
