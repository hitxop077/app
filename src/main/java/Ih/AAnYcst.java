package Ih;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"LIh/AAnYcst;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "", "getTheme", "()I", "", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "njNibPNp", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Ih.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0080AAnYcst implements Function2 {
        public final /* synthetic */ boolean vo5p9AUA;

        /* JADX INFO: renamed from: Ih.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ AAnYcst njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public MY3jR(AAnYcst aAnYcst, boolean z10) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = z10;
            }

            public static final Unit ivfTYNl(AAnYcst aAnYcst) {
                aAnYcst.dismissAllowingStateLoss();
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(Activity activity, AAnYcst aAnYcst, Ih.MY3jR action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof Ih.MY3jR.RFQ3AA8) {
                    p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                    hicDZW.gA0EO(((Ih.MY3jR.RFQ3AA8) action).eszJ2B0a());
                    net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(activity, "uth_passbook_menu_sound_settings_changed", CollectionsKt.arrayListOf(hicDZW.rjljd6i() ? "changed from off to on" : "changed from on to off", null, null, null, "carousel view"));
                } else {
                    if (action instanceof Ih.MY3jR.AAnYcst) {
                        net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(activity, "uth_passbook_menu_item_clicked", CollectionsKt.arrayListOf(((Ih.MY3jR.AAnYcst) action).aXYSYCVY()));
                    }
                    aAnYcst.dismissAllowingStateLoss();
                }
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(942518063, i10, -1, "net.one97.paytm.passbook.settings.SettingsBSDialogFragment.onViewCreated.<anonymous>.<anonymous> (SettingsBSDialogFragment.kt:69)");
                }
                Bundle arguments = this.njNibPNp.getArguments();
                Object parcelableArrayList = arguments != null ? arguments.getParcelableArrayList("setting_menu_list") : null;
                if (parcelableArrayList != null) {
                    boolean z10 = this.vo5p9AUA;
                    final AAnYcst aAnYcst = this.njNibPNp;
                    final Activity activity = (Activity) sFMiYa.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                    sFMiYa.rJCQt16(-2121448881);
                    boolean zMTWLV = sFMiYa.mTWLV(parcelableArrayList);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        sFMiYa.z3luKc(parcelableArrayList);
                    } else {
                        parcelableArrayList = objSgXstV;
                    }
                    ArrayList arrayList = (ArrayList) parcelableArrayList;
                    sFMiYa.uYRSwDm();
                    float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * 0.75f);
                    sFMiYa.rJCQt16(-2121431899);
                    boolean zANB31q = sFMiYa.aNB31q(activity) | sFMiYa.mTWLV(aAnYcst);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: Ih.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AAnYcst.C0080AAnYcst.MY3jR.zDWsfFRp(activity, aAnYcst, (MY3jR) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function1 function1 = (Function1) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-2121380848);
                    boolean zMTWLV2 = sFMiYa.mTWLV(aAnYcst);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: Ih.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AAnYcst.C0080AAnYcst.MY3jR.ivfTYNl(aAnYcst);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    JmXmcSi.d3penA(arrayList, z10, fQLLw0g, function1, (Function0) objSgXstV3, sFMiYa, 0);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public C0080AAnYcst(boolean z10) {
            this.vo5p9AUA = z10;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1549222955, i10, -1, "net.one97.paytm.passbook.settings.SettingsBSDialogFragment.onViewCreated.<anonymous> (SettingsBSDialogFragment.kt:68)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(942518063, true, new MY3jR(AAnYcst.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: Ih.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, List menuSection) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(menuSection, "menuSection");
            AAnYcst aAnYcst = new AAnYcst();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("setting_menu_list", (ArrayList) CollectionsKt.toCollection(menuSection, new ArrayList()));
            aAnYcst.setArguments(bundle);
            aAnYcst.show(fragmentManager, "SettingsBSDialogFragment");
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.layout_compose_bs, container, false);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setDraggable(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        boolean zRjljd6i = p477pi.HicDZW.eszJ2B0a.rjljd6i();
        ComposeView composeView = (ComposeView) view.findViewById(net.one97.paytm.passbook.U080F.compose_view);
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1549222955, true, new C0080AAnYcst(zRjljd6i)));
        }
    }
}
