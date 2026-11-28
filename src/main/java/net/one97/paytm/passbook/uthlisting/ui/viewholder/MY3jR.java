package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MY3jR extends RecyclerView.GMtmhHQ {
    public static final AAnYcst njNibPNp = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final MY3jR eszJ2B0a(LayoutInflater inflater, ViewGroup parent, int i10, InterfaceC1792MY3jR interfaceC1792MY3jR) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (i10 == 6) {
                return net.one97.paytm.passbook.upipassbook.ItX6BnZf.c7YX1WU9.eszJ2B0a(inflater, parent, interfaceC1792MY3jR instanceof net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst ? (net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst) interfaceC1792MY3jR : null);
            }
            if (i10 == 13) {
                return p536rh.RFQ3AA8.xINpNt2d.eszJ2B0a(inflater, parent, interfaceC1792MY3jR);
            }
            if (i10 == 16) {
                return net.one97.paytm.passbook.upipassbook.GU39Hcg.xINpNt2d.eszJ2B0a(inflater, parent, interfaceC1792MY3jR instanceof net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR ? (net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR) interfaceC1792MY3jR : null);
            }
            if (i10 != 22) {
                return p536rh.AAnYcst.gmzPK.eszJ2B0a(inflater, parent, interfaceC1792MY3jR instanceof p506qh.MY3jR ? (p506qh.MY3jR) interfaceC1792MY3jR : null);
            }
            return net.one97.paytm.passbook.v2.home.ui.HicDZW.gmzPK.eszJ2B0a(inflater, parent, interfaceC1792MY3jR);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1792MY3jR {
        FragmentActivity rjljd6i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void bsO5Vo(Mg.JmXmcSi jmXmcSi);

    public final void n84TFkA9(Mg.U080F model) {
        Intrinsics.checkNotNullParameter(model, "model");
        bsO5Vo(model.eLbhX59K());
    }
}
