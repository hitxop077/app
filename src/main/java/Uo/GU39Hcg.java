package Uo;

import To.NUIvmoc;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"LUo/GU39Hcg;", "LDo/AAnYcst;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "wPmIc", "()I", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LTo/NUIvmoc;", "njNibPNp", "LTo/NUIvmoc;", "createMandateBottomSheetListener", "vo5p9AUA", "I", "currentSelectedIndex", "LUo/JQAVH;", "gmzPK", "LUo/JQAVH;", "adapter", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends Do.AAnYcst {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public JQAVH adapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public NUIvmoc createMandateBottomSheetListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int currentSelectedIndex = -1;

    /* JADX INFO: renamed from: Uo.GU39Hcg$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, int i10) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            GU39Hcg gU39Hcg = new GU39Hcg();
            Bundle bundle = new Bundle();
            bundle.putInt("current selected index", i10);
            gU39Hcg.setArguments(bundle);
            gU39Hcg.show(fragmentManager, "");
        }

        public Companion() {
        }
    }

    public static final void tGEOvI2(GU39Hcg gU39Hcg, View view) {
        gU39Hcg.dismiss();
    }

    public static final Unit zECWbFJ(GU39Hcg gU39Hcg, int i10) {
        NUIvmoc nUIvmoc = gU39Hcg.createMandateBottomSheetListener;
        if (nUIvmoc != null) {
            nUIvmoc.iQJlO(i10 + 1);
        }
        gU39Hcg.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof NUIvmoc) {
            this.createMandateBottomSheetListener = (NUIvmoc) context;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.currentSelectedIndex = requireArguments().getInt("current selected index", -1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        net.one97.paytm.upi.databinding.SFMiYa sFMiYaEszJ2B0a = net.one97.paytm.upi.databinding.SFMiYa.eszJ2B0a(view);
        Intrinsics.checkNotNullExpressionValue(sFMiYaEszJ2B0a, "bind(...)");
        this.adapter = new JQAVH(this.currentSelectedIndex - 1, new Function1() { // from class: Uo.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.zECWbFJ(this.njNibPNp, ((Integer) obj).intValue());
            }
        });
        sFMiYaEszJ2B0a.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Uo.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GU39Hcg.tGEOvI2(this.njNibPNp, view2);
            }
        });
        JQAVH jqavh = null;
        sFMiYaEszJ2B0a.gmzPK.setItemAnimator(null);
        RecyclerView recyclerView = sFMiYaEszJ2B0a.gmzPK;
        JQAVH jqavh2 = this.adapter;
        if (jqavh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            jqavh = jqavh2;
        }
        recyclerView.setAdapter(jqavh);
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.bottom_sheet_generic_payment_day;
    }
}
