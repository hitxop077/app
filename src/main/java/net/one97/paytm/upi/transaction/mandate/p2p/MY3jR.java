package net.one97.paytm.upi.transaction.mandate.p2p;

import To.NUIvmoc;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.SFMiYa;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/p2p/MY3jR;", "LDo/AAnYcst;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "wPmIc", "()I", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LTo/NUIvmoc;", "njNibPNp", "LTo/NUIvmoc;", "createMandateBottomSheetListener", "vo5p9AUA", "I", "currentSelectedIndex", "gmzPK", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Do.AAnYcst {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public NUIvmoc createMandateBottomSheetListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int currentSelectedIndex = -1;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.p2p.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, int i10) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putInt("current selected index", i10);
            mY3jR.setArguments(bundle);
            mY3jR.show(fragmentManager, "");
        }

        public Companion() {
        }
    }

    public static final void tGEOvI2(net.one97.paytm.upi.databinding.NUIvmoc nUIvmoc, MY3jR mY3jR, RadioGroup radioGroup, int i10) {
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        RadioGroup typeRadioGroup = nUIvmoc.gmzPK;
        Intrinsics.checkNotNullExpressionValue(typeRadioGroup, "typeRadioGroup");
        int iZDWsfFRp = ExtensionsKt.zDWsfFRp(typeRadioGroup);
        if (iZDWsfFRp != mY3jR.currentSelectedIndex) {
            NUIvmoc nUIvmoc2 = mY3jR.createMandateBottomSheetListener;
            if (nUIvmoc2 != null) {
                nUIvmoc2.pjLCAo(iZDWsfFRp);
            }
            mY3jR.dismiss();
        }
    }

    public static final void zECWbFJ(MY3jR mY3jR, View view) {
        mY3jR.dismiss();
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
        final net.one97.paytm.upi.databinding.NUIvmoc nUIvmocEszJ2B0a = net.one97.paytm.upi.databinding.NUIvmoc.eszJ2B0a(view);
        Intrinsics.checkNotNullExpressionValue(nUIvmocEszJ2B0a, "bind(...)");
        nUIvmocEszJ2B0a.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: To.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                net.one97.paytm.upi.transaction.mandate.p2p.MY3jR.zECWbFJ(this.njNibPNp, view2);
            }
        });
        nUIvmocEszJ2B0a.gmzPK.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: To.JmXmcSi
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                net.one97.paytm.upi.transaction.mandate.p2p.MY3jR.tGEOvI2(nUIvmocEszJ2B0a, this, radioGroup, i10);
            }
        });
        RadioGroup typeRadioGroup = nUIvmocEszJ2B0a.gmzPK;
        Intrinsics.checkNotNullExpressionValue(typeRadioGroup, "typeRadioGroup");
        RadioButton radioButtonELbhX59K = ExtensionsKt.eLbhX59K(typeRadioGroup, this.currentSelectedIndex);
        if (radioButtonELbhX59K != null) {
            radioButtonELbhX59K.setTypeface(Typeface.SANS_SERIF, 1);
        }
        RadioGroup typeRadioGroup2 = nUIvmocEszJ2B0a.gmzPK;
        Intrinsics.checkNotNullExpressionValue(typeRadioGroup2, "typeRadioGroup");
        RadioButton radioButtonELbhX59K2 = ExtensionsKt.eLbhX59K(typeRadioGroup2, this.currentSelectedIndex);
        if (radioButtonELbhX59K2 != null) {
            radioButtonELbhX59K2.setChecked(true);
        }
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return SFMiYa.bottom_sheet_payment_frequency;
    }
}
