package p569sk;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Zj.Lx1jI;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p363lp.GU39Hcg;
import p394mp.U080F;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH extends RecyclerView.GMtmhHQ {
    public final Context gmzPK;
    public final U080F njNibPNp;
    public final Lx1jI vo5p9AUA;
    public final Lx1jI xINpNt2d;
    public UpiSinglePspBankAccount zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(U080F binding, Lx1jI listener, Context context) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = binding;
        this.vo5p9AUA = listener;
        this.gmzPK = context;
        Lx1jI lx1jI = new Lx1jI();
        this.xINpNt2d = lx1jI;
        lx1jI.oZ7qYn(true);
        binding.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: sk.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.n84TFkA9(this.njNibPNp, view);
            }
        });
        binding.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: sk.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.bsO5Vo(this.njNibPNp, view);
            }
        });
        binding.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: sk.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.sMxPLer(this.njNibPNp, view);
            }
        });
    }

    public static void bsO5Vo(JQAVH jqavh, View view) {
        if (!LNd998w.dhljW(view.getContext())) {
            Lx1jI lx1jI = jqavh.vo5p9AUA;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lx1jI.eszJ2B0a(context);
            return;
        }
        UpiBankPspDetail pspLinkedAccount = jqavh.eImdmIyv().getPspLinkedAccount();
        Boolean boolValueOf = pspLinkedAccount != null ? Boolean.valueOf(pspLinkedAccount.isMpinSet()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return;
        }
        jqavh.vo5p9AUA.ivfTYNl(jqavh.eImdmIyv(), jqavh.getAdapterPosition());
    }

    public static void n84TFkA9(JQAVH jqavh, View view) {
        if (LNd998w.dhljW(view.getContext())) {
            return;
        }
        Lx1jI lx1jI = jqavh.vo5p9AUA;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        lx1jI.eszJ2B0a(context);
    }

    public static void sMxPLer(JQAVH jqavh, View view) {
        if (!LNd998w.dhljW(view.getContext())) {
            Lx1jI lx1jI = jqavh.vo5p9AUA;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lx1jI.eszJ2B0a(context);
            return;
        }
        Lx1jI lx1jI2 = jqavh.xINpNt2d;
        int adapterPosition = jqavh.getAdapterPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(adapterPosition);
        lx1jI2.ivfTYNl(sb2.toString());
        jqavh.vo5p9AUA.eLbhX59K(jqavh.eImdmIyv(), jqavh.getAdapterPosition());
    }

    public final void c1pvtY(UpiSinglePspBankAccount upiPluginBankAccount, boolean z10) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
        mK94T(upiPluginBankAccount);
        U080F u080f = this.njNibPNp;
        u080f.xnFvJEz.setText(ZTkvew3.mK94T(this.itemView.getContext(), upiPluginBankAccount.getBank(), upiPluginBankAccount.getMaskedAccountNumber(), ZTkvew3.MY3jR.TYPE_CC));
        if (TextUtils.isEmpty(upiPluginBankAccount.getName())) {
            TextView tvCCHolderName = u080f.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(tvCCHolderName, "tvCCHolderName");
            ZKBAd.eszJ2B0a(tvCCHolderName);
        } else {
            TextView tvCCHolderName2 = u080f.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(tvCCHolderName2, "tvCCHolderName");
            ZKBAd.osx7Pl0E(tvCCHolderName2);
        }
        u080f.cOkM2.setText(Html.fromHtml(this.gmzPK.getString(GU39Hcg.upi_cc_note), 63));
        u080f.bBHqyf.setText(this.itemView.getContext().getString(GU39Hcg.upi_cc_verified_name, upiPluginBankAccount.getName()));
        Group group = u080f.i2VlO;
        UpiBankPspDetail pspLinkedAccount = upiPluginBankAccount.getPspLinkedAccount();
        Boolean boolValueOf = pspLinkedAccount != null ? Boolean.valueOf(pspLinkedAccount.isMpinSet()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        group.setVisibility(!boolValueOf.booleanValue() ? 0 : 8);
        VVpVRy.aNB31q(u080f.zYD7SXW6, upiPluginBankAccount.getIfsc(), this.itemView.getContext(), "TPAP_UPI", "/mt_settingspage");
        Lx1jI lx1jI = this.xINpNt2d;
        UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout = u080f.ca3iT;
        int adapterPosition = getAdapterPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(adapterPosition);
        lx1jI.zDWsfFRp(upiPluginSwipeRevealLayout, sb2.toString());
        if (z10) {
            u080f.xINpNt2d.setVisibility(8);
        }
        u080f.xINpNt2d.setText(this.itemView.getContext().getString(GU39Hcg.default_delete));
        if (upiPluginBankAccount.isProgress()) {
            SFMiYa.aXYSYCVY(u080f.vskcqLTQ);
        } else {
            SFMiYa.eLbhX59K(u080f.vskcqLTQ);
        }
    }

    public final UpiSinglePspBankAccount eImdmIyv() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.zYD7SXW6;
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPluginBankAccount");
        return null;
    }

    public final void mK94T(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "<set-?>");
        this.zYD7SXW6 = upiSinglePspBankAccount;
    }
}
