package net.one97.paytm.recharge.metro.activity;

import Yl.LNd998w;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.pairip.VMRunner;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.utility.CJRUtilityAlertV2;
import net.one97.paytm.recharge.model.utility.CJRUtilityAttributesV2;
import net.one97.paytm.recharge.model.utility.CJRUtilityProductV2;
import net.one97.paytm.recharge.model.utility.CJRUtilityVariantV2;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-¨\u00061"}, d2 = {"Lnet/one97/paytm/recharge/metro/activity/AJRActiveMetroPassActivity;", "Lnet/one97/paytm/recharge/metro/activity/CJRBaseMetroActivity;", "Landroid/view/View$OnClickListener;", "LYl/LNd998w$AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "", "productName", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "ticket", "nMgzJAb", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;)V", "Lnet/one97/paytm/recharge/model/utility/CJRUtilityVariantV2;", "sRtu3PUY", "Lnet/one97/paytm/recharge/model/utility/CJRUtilityVariantV2;", SFMiYa.INSURANCE_VARIENT, "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", "ytgMq", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", "cartProduct", "lw3QOa", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "activePass", "", "qLTwSRg", "Ljava/util/List;", "activeTickets", "LYl/LNd998w;", "kEFka3", "LYl/LNd998w;", "generateTicketDialog", "", "nhkrxQ", "Z", "hasActiveTicket", "gzG2nSGx", "Ljava/lang/String;", "titleText", "aunfN", "mCategoryVerticalName", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AJRActiveMetroPassActivity extends CJRBaseMetroActivity implements View.OnClickListener, LNd998w.AAnYcst {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String mCategoryVerticalName = "";

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String titleText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public LNd998w generateTicketDialog;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public CJRActiveMetroTicketModel activePass;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean hasActiveTicket;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public List activeTickets;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public CJRUtilityVariantV2 variant;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public CJROrderSummaryProductDetail cartProduct;

    @Override // Yl.LNd998w.AAnYcst
    public void nMgzJAb(String productName, CJRActiveMetroTicketModel ticket) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intent intentPutExtra = new Intent().putExtra("operator", productName).putExtra("vertical_name", this.mCategoryVerticalName).putExtra(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, ticket);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        startActivity(new Intent(this, (Class<?>) AJRActiveMetroTicketListActivity.class).putExtras(intentPutExtra));
        setResult(1006, intentPutExtra);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CJRAttributes attributes;
        CJRAttributes attributes2;
        CJRUtilityProductV2 product;
        CJRUtilityAttributesV2 attributes3;
        CJRUtilityProductV2 product2;
        CJRUtilityAttributesV2 attributes4;
        String alert_message = null;
        alert = null;
        alert = null;
        Serializable alert = null;
        alert_message = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = VVpVRy.txt_generate_ticket;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            if (this.hasActiveTicket) {
                Intent intent = new Intent();
                List list = this.activeTickets;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.io.Serializable");
                Intent intentPutExtra = intent.putExtra(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, (Serializable) list).putExtra("vertical_name", this.mCategoryVerticalName);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                startActivity(new Intent(this, (Class<?>) AJRActiveMetroTicketListActivity.class).putExtras(intentPutExtra));
                return;
            }
            if (this.generateTicketDialog == null) {
                Bundle bundle = new Bundle();
                bundle.putString("operator", this.titleText);
                bundle.putSerializable(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, this.activePass);
                CJRUtilityVariantV2 cJRUtilityVariantV2 = this.variant;
                if (((cJRUtilityVariantV2 == null || (product2 = cJRUtilityVariantV2.getProduct()) == null || (attributes4 = product2.getAttributes()) == null) ? null : attributes4.getAlert()) != null) {
                    CJRUtilityVariantV2 cJRUtilityVariantV3 = this.variant;
                    if (cJRUtilityVariantV3 != null && (product = cJRUtilityVariantV3.getProduct()) != null && (attributes3 = product.getAttributes()) != null) {
                        alert = attributes3.getAlert();
                    }
                    bundle.putSerializable("extra_home_data", alert);
                } else if (this.cartProduct != null) {
                    CJRUtilityAlertV2 cJRUtilityAlertV2 = new CJRUtilityAlertV2();
                    CJROrderSummaryProductDetail cJROrderSummaryProductDetail = this.cartProduct;
                    cJRUtilityAlertV2.setHeading((cJROrderSummaryProductDetail == null || (attributes2 = cJROrderSummaryProductDetail.getAttributes()) == null) ? null : attributes2.getAlert_heading());
                    CJROrderSummaryProductDetail cJROrderSummaryProductDetail2 = this.cartProduct;
                    if (cJROrderSummaryProductDetail2 != null && (attributes = cJROrderSummaryProductDetail2.getAttributes()) != null) {
                        alert_message = attributes.getAlert_message();
                    }
                    cJRUtilityAlertV2.setMessage(alert_message);
                    cJRUtilityAlertV2.setPositive_btn_txt(getString(Gyx10a.confirm));
                    bundle.putSerializable("extra_home_data", cJRUtilityAlertV2);
                }
                Fragment fragmentInstantiate = Fragment.instantiate(this, LNd998w.class.getName(), bundle);
                Intrinsics.checkNotNull(fragmentInstantiate, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJRMetroGenerateQrCodeDialogFragment");
                this.generateTicketDialog = (LNd998w) fragmentInstantiate;
            }
            LNd998w lNd998w = this.generateTicketDialog;
            if (lNd998w != null) {
                lNd998w.oBgel(this);
            }
            LNd998w lNd998w2 = this.generateTicketDialog;
            if (lNd998w2 != null) {
                lNd998w2.show(getSupportFragmentManager(), LNd998w.class.getName());
            }
        }
    }

    @Override // net.one97.paytm.recharge.metro.activity.CJRBaseMetroActivity, net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("pprNqCnx3oFiTh53", new Object[]{this, savedInstanceState});
    }
}
