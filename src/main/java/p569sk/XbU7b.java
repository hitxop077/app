package p569sk;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Z1.RXa.UMYqOM;
import Zj.Lx1jI;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p363lp.GU39Hcg;
import p394mp.VI3TfJlk;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b extends RecyclerView.GMtmhHQ {
    public final int gmzPK;
    public final VI3TfJlk njNibPNp;
    public final Lx1jI vo5p9AUA;
    public final Lx1jI xINpNt2d;
    public UpiSinglePspBankAccount zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(VI3TfJlk binding, Lx1jI listener, int i10) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = listener;
        this.gmzPK = i10;
        Lx1jI lx1jI = new Lx1jI();
        this.xINpNt2d = lx1jI;
        lx1jI.oZ7qYn(true);
        binding.ca3iT.setOnClickListener(new View.OnClickListener() { // from class: sk.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.c1pvtY(this.njNibPNp, view);
            }
        });
        binding.cOkM2.setOnClickListener(new View.OnClickListener() { // from class: sk.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.eImdmIyv(this.njNibPNp, view);
            }
        });
        binding.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: sk.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.mK94T(this.njNibPNp, view);
            }
        });
    }

    public static final void eImdmIyv(XbU7b xbU7b, View view) {
        if (!LNd998w.dhljW(view.getContext())) {
            Lx1jI lx1jI = xbU7b.vo5p9AUA;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lx1jI.eszJ2B0a(context);
            return;
        }
        UpiBankPspDetail pspLinkedAccount = xbU7b.nyeBEo().getPspLinkedAccount();
        if (pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) {
            xbU7b.vo5p9AUA.ivfTYNl(xbU7b.nyeBEo(), xbU7b.getAdapterPosition());
        }
    }

    public static final void mK94T(XbU7b xbU7b, View view) {
        if (!LNd998w.dhljW(view.getContext())) {
            Lx1jI lx1jI = xbU7b.vo5p9AUA;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lx1jI.eszJ2B0a(context);
            return;
        }
        Lx1jI lx1jI2 = xbU7b.xINpNt2d;
        int adapterPosition = xbU7b.getAdapterPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(adapterPosition);
        lx1jI2.ivfTYNl(sb2.toString());
        xbU7b.vo5p9AUA.eLbhX59K(xbU7b.nyeBEo(), xbU7b.getAdapterPosition());
    }

    public final void eTQUrp(UpiSinglePspBankAccount upiPluginBankAccount, boolean z10) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
        wtGiK9b(upiPluginBankAccount);
        if (upiPluginBankAccount.isSelected()) {
            this.njNibPNp.vskcqLTQ.setVisibility(0);
        } else {
            this.njNibPNp.vskcqLTQ.setVisibility(8);
        }
        if (this.gmzPK > 1) {
            AppCompatRadioButton defaultBankRB = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(defaultBankRB, "defaultBankRB");
            ZKBAd.osx7Pl0E(defaultBankRB);
        } else {
            AppCompatRadioButton defaultBankRB2 = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(defaultBankRB2, "defaultBankRB");
            ZKBAd.eszJ2B0a(defaultBankRB2);
        }
        this.njNibPNp.pz7TsV.setChecked(upiPluginBankAccount.isSelected());
        this.njNibPNp.xINpNt2d.setText(ZTkvew3.mK94T(this.itemView.getContext(), upiPluginBankAccount.getBank(), upiPluginBankAccount.getMaskedAccountNumber(), ZTkvew3.MY3jR.BANK_ACC_NO));
        if (TextUtils.isEmpty(upiPluginBankAccount.getName())) {
            this.njNibPNp.fdmP9GD.setVisibility(8);
        } else {
            this.njNibPNp.fdmP9GD.setVisibility(0);
        }
        this.njNibPNp.fdmP9GD.setText(this.itemView.getContext().getString(GU39Hcg.upi_bank_verified_name, upiPluginBankAccount.getName()));
        Group group = this.njNibPNp.xnFvJEz;
        UpiBankPspDetail pspLinkedAccount = upiPluginBankAccount.getPspLinkedAccount();
        group.setVisibility(((pspLinkedAccount != null && pspLinkedAccount.isMpinSet()) || !upiPluginBankAccount.isSelected()) ? 8 : 0);
        VVpVRy.aNB31q(this.njNibPNp.zYD7SXW6, upiPluginBankAccount.getIfsc(), this.itemView.getContext(), "TPAP_UPI", "/mt_settingspage");
        Lx1jI lx1jI = this.xINpNt2d;
        UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout = this.njNibPNp.sRtu3PUY;
        int adapterPosition = getAdapterPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(adapterPosition);
        lx1jI.zDWsfFRp(upiPluginSwipeRevealLayout, sb2.toString());
        if (z10) {
            this.njNibPNp.dNE3s.setVisibility(8);
        }
        this.njNibPNp.dNE3s.setText(this.itemView.getContext().getString(GU39Hcg.default_delete));
        if (upiPluginBankAccount.isProgress()) {
            SFMiYa.aXYSYCVY(this.njNibPNp.zigsCJW);
        } else {
            SFMiYa.eLbhX59K(this.njNibPNp.zigsCJW);
        }
    }

    public final UpiSinglePspBankAccount nyeBEo() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.zYD7SXW6;
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPluginBankAccount");
        return null;
    }

    public final void wtGiK9b(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "<set-?>");
        this.zYD7SXW6 = upiSinglePspBankAccount;
    }

    public static final void c1pvtY(XbU7b xbU7b, View view) {
        if (LNd998w.dhljW(view.getContext())) {
            if (!xbU7b.nyeBEo().isSelected()) {
                xbU7b.vo5p9AUA.osx7Pl0E(xbU7b.nyeBEo(), xbU7b.getAdapterPosition(), 0);
            }
        } else {
            Lx1jI lx1jI = xbU7b.vo5p9AUA;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, UMYqOM.SljaOqxyNnje);
            lx1jI.eszJ2B0a(context);
        }
    }
}
