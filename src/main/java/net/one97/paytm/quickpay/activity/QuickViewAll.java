package net.one97.paytm.quickpay.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Future;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.quick_pay.DeleteQuickPayResponse;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderProduct;
import net.one97.paytm.common.entity.recharge.CJRMarkAsPaidResponse;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.recharge.common.utils.RkdvoZ;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionListModel;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.OhhnIqrf;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickViewAll extends QuickPaymentActivity implements View.OnClickListener, net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b, net.one97.paytm.quickpay.adapter.AAnYcst.N1vNRFSd {
    public IJRPaytmDataModel dNE3s;
    public p601tl.MY3jR fdmP9GD;
    public List gmzPK;
    public TextView pz7TsV;
    public RecyclerView vo5p9AUA;
    public boolean vskcqLTQ;
    public ImageView xINpNt2d;
    public Future xnFvJEz;
    public net.one97.paytm.quickpay.adapter.AAnYcst zYD7SXW6;
    public final int i2VlO = 204;
    public final int zigsCJW = 205;
    public final String ca3iT = "is_refresh_needed";
    public final String bBHqyf = "key_is_delete_automatic";
    public String cOkM2 = "Something went wrong";
    public String sRtu3PUY = "Error";
    public String ytgMq = "Authorization";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ int njNibPNp;

        public AAnYcst(int i10) {
            this.njNibPNp = i10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickViewAll.this.removeProgressDialog();
            QuickViewAll quickViewAll = QuickViewAll.this;
            quickViewAll.gmzPK(quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickViewAll.this.removeProgressDialog();
            if (iJRPaytmDataModel == null) {
                QuickViewAll quickViewAll = QuickViewAll.this;
                quickViewAll.gmzPK(quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
                return;
            }
            QuickListResponse quickListResponse = (QuickListResponse) iJRPaytmDataModel;
            Payload payload = quickListResponse.getPayload();
            if (payload == null || payload.getStandingInstructionList() == null || payload.getStandingInstructionList().size() <= 0) {
                String responseMessage = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = QuickViewAll.this.cOkM2;
                }
                QuickViewAll quickViewAll2 = QuickViewAll.this;
                quickViewAll2.gmzPK(quickViewAll2.sRtu3PUY, responseMessage);
                return;
            }
            StandingInstructionList standingInstructionList = payload.getStandingInstructionList().get(0);
            if (standingInstructionList == null) {
                String responseMessage2 = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage2)) {
                    responseMessage2 = QuickViewAll.this.cOkM2;
                }
                QuickViewAll quickViewAll3 = QuickViewAll.this;
                quickViewAll3.gmzPK(quickViewAll3.sRtu3PUY, responseMessage2);
                return;
            }
            p540rl.MY3jR.eszJ2B0a(QuickViewAll.this, standingInstructionList);
            if (QuickViewAll.this.zYD7SXW6 != null) {
                QuickViewAll.this.zYD7SXW6.fk0tr(this.njNibPNp, standingInstructionList.isMarkedAsPaid());
            }
            if (QuickViewAll.this.fdmP9GD != null) {
                QuickViewAll.this.fdmP9GD.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements Runnable {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!p497q7.LNd998w.iQPti(QuickViewAll.this)) {
                    QuickViewAll.this.wF4dOnYr(PaymentReminderCreationActivity.class.getName(), true, QuickViewAll.this.getString(R.string.hello_sign_in), null, false);
                } else {
                    QuickViewAll.this.startActivity(new Intent(QuickViewAll.this, (Class<?>) PaymentReminderCreationActivity.class));
                }
            }
        }

        public GU39Hcg() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QuickViewAll.this.runOnUiThread(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements p570sl.RFQ3AA8 {
        public final /* synthetic */ int eszJ2B0a;

        public HicDZW(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // p570sl.RFQ3AA8
        public void eszJ2B0a(int i10) {
            if (i10 == 2) {
                QuickViewAll.this.finish();
            } else {
                if (i10 != 4 || QuickViewAll.this.zYD7SXW6 == null) {
                    return;
                }
                QuickViewAll.this.zYD7SXW6.c1pvtY(this.eszJ2B0a);
                QuickViewAll.this.zYD7SXW6.updateList(net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().dUI84());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements p570sl.AAnYcst {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ IJRDataModel eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements RkdvoZ.LNd998w {
            public AAnYcst() {
            }

            @Override // net.one97.paytm.recharge.common.utils.RkdvoZ.LNd998w
            public void eszJ2B0a(int i10, CJRFrequentOrder cJRFrequentOrder) {
                QuickViewAll.this.removeProgressDialog();
                if (1007 == i10) {
                    net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().uTIfLNK0();
                    if (QuickViewAll.this.gmzPK == null || QuickViewAll.this.gmzPK.size() <= 0 || cJRFrequentOrder == null) {
                        return;
                    }
                    QuickViewAll.this.gmzPK.remove(cJRFrequentOrder);
                    QuickViewAll.this.zYD7SXW6.notifyDataSetChanged();
                }
            }

            @Override // net.one97.paytm.recharge.common.utils.RkdvoZ.LNd998w
            public void onError() {
                QuickViewAll.this.removeProgressDialog();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements RkdvoZ.LNd998w {
            public MY3jR() {
            }

            @Override // net.one97.paytm.recharge.common.utils.RkdvoZ.LNd998w
            public void eszJ2B0a(int i10, CJRFrequentOrder cJRFrequentOrder) {
                QuickViewAll.this.removeProgressDialog();
                if (1007 == i10) {
                    net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().uTIfLNK0();
                    if (QuickViewAll.this.gmzPK == null || QuickViewAll.this.gmzPK.size() <= 0 || cJRFrequentOrder == null) {
                        return;
                    }
                    QuickViewAll.this.gmzPK.remove(cJRFrequentOrder);
                    QuickViewAll.this.zYD7SXW6.notifyDataSetChanged();
                }
            }

            @Override // net.one97.paytm.recharge.common.utils.RkdvoZ.LNd998w
            public void onError() {
                QuickViewAll.this.removeProgressDialog();
            }
        }

        public JQAVH(IJRDataModel iJRDataModel, boolean z10) {
            this.eszJ2B0a = iJRDataModel;
            this.aXYSYCVY = z10;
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
        @Override // p570sl.AAnYcst
        public void eszJ2B0a(int i10) {
            if (i10 == 1) {
                IJRDataModel iJRDataModel = this.eszJ2B0a;
                if (iJRDataModel instanceof StandingInstructionList) {
                    QuickViewAll.this.iKLSkMU1((StandingInstructionList) iJRDataModel);
                } else if ((iJRDataModel instanceof CJRFrequentOrder) && p497q7.LNd998w.dhljW(QuickViewAll.this)) {
                    QuickViewAll quickViewAll = QuickViewAll.this;
                    quickViewAll.showProgressDialog(quickViewAll, quickViewAll.getResources().getString(R.string.loading));
                    if (this.aXYSYCVY) {
                        new RkdvoZ(QuickViewAll.this, new MY3jR()).rjljd6i(QuickViewAll.this, (CJRFrequentOrder) this.eszJ2B0a);
                    } else {
                        new RkdvoZ(QuickViewAll.this, new AAnYcst()).ivfTYNl(QuickViewAll.this, (CJRFrequentOrder) this.eszJ2B0a);
                    }
                }
                if (QuickViewAll.this.zYD7SXW6 != null) {
                    QuickViewAll.this.zYD7SXW6.notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ int njNibPNp;

        public LNd998w(int i10) {
            this.njNibPNp = i10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = QuickViewAll.this.sRtu3PUY;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            CJRMarkAsPaidResponse cJRMarkAsPaidResponse = (CJRMarkAsPaidResponse) iJRPaytmDataModel;
            if (cJRMarkAsPaidResponse.getStatus() == 200) {
                String message = cJRMarkAsPaidResponse.getMessage();
                if (TextUtils.isEmpty(message) || !message.equalsIgnoreCase("OK")) {
                    String unused = QuickViewAll.this.sRtu3PUY;
                } else if (QuickViewAll.this.gmzPK != null) {
                    QuickViewAll.this.vskcqLTQ = true;
                    QuickViewAll.this.zYD7SXW6.jdF33N(QuickViewAll.this.gmzPK, this.njNibPNp);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements p570sl.AAnYcst {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ StandingInstructionList eszJ2B0a;

        public Lx1jI(StandingInstructionList standingInstructionList, int i10) {
            this.eszJ2B0a = standingInstructionList;
            this.aXYSYCVY = i10;
        }

        @Override // p570sl.AAnYcst
        public void eszJ2B0a(int i10) {
            if (i10 == 5 || i10 == 5) {
                QuickViewAll.this.rpQQ1bZ(this.eszJ2B0a.getId(), "QUICK_PAYMENTS", !this.eszJ2B0a.isMarkedAsPaid(), this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(String str, int i10) {
            this.njNibPNp = str;
            this.vo5p9AUA = i10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickViewAll.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(QuickViewAll.this, null, null, networkCustomError, false, false);
            } else {
                QuickViewAll quickViewAll = QuickViewAll.this;
                p601tl.N1vNRFSd.eszJ2B0a(quickViewAll, quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickViewAll.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof DeleteQuickPayResponse)) {
                QuickViewAll quickViewAll = QuickViewAll.this;
                p601tl.N1vNRFSd.eszJ2B0a(quickViewAll, quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
                return;
            }
            DeleteQuickPayResponse deleteQuickPayResponse = (DeleteQuickPayResponse) iJRPaytmDataModel;
            if (deleteQuickPayResponse.getResponseCode() == 200) {
                QuickViewAll.this.rIHX3(this.njNibPNp, this.vo5p9AUA);
                return;
            }
            String responseMessage = deleteQuickPayResponse.getResponseMessage();
            if (TextUtils.isEmpty(responseMessage)) {
                responseMessage = QuickViewAll.this.cOkM2;
            }
            QuickViewAll quickViewAll2 = QuickViewAll.this;
            p601tl.N1vNRFSd.eszJ2B0a(quickViewAll2, quickViewAll2.sRtu3PUY, responseMessage);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickViewAll.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements p570sl.AAnYcst {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ IJRDataModel eszJ2B0a;

        public RFQ3AA8(IJRDataModel iJRDataModel, int i10, String str) {
            this.eszJ2B0a = iJRDataModel;
            this.aXYSYCVY = i10;
            this.eLbhX59K = str;
        }

        @Override // p570sl.AAnYcst
        public void eszJ2B0a(int i10) {
            if (i10 == 5) {
                if (QuickViewAll.this.fdmP9GD != null) {
                    QuickViewAll.this.fdmP9GD.dismiss();
                }
                QuickViewAll.this.fUgw8K(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements PaytmCommonApiListener {
        public final /* synthetic */ StandingInstructionList njNibPNp;

        public VVpVRy(StandingInstructionList standingInstructionList) {
            this.njNibPNp = standingInstructionList;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickViewAll.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(QuickViewAll.this, null, null, networkCustomError, false, false);
            } else {
                QuickViewAll quickViewAll = QuickViewAll.this;
                p601tl.N1vNRFSd.eszJ2B0a(quickViewAll, quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickViewAll.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof DeleteQuickPayResponse)) {
                QuickViewAll quickViewAll = QuickViewAll.this;
                p601tl.N1vNRFSd.eszJ2B0a(quickViewAll, quickViewAll.sRtu3PUY, QuickViewAll.this.cOkM2);
                return;
            }
            DeleteQuickPayResponse deleteQuickPayResponse = (DeleteQuickPayResponse) iJRPaytmDataModel;
            if (deleteQuickPayResponse.getResponseCode() != 200) {
                String responseMessage = deleteQuickPayResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = QuickViewAll.this.cOkM2;
                }
                QuickViewAll quickViewAll2 = QuickViewAll.this;
                p601tl.N1vNRFSd.eszJ2B0a(quickViewAll2, quickViewAll2.sRtu3PUY, responseMessage);
                return;
            }
            this.njNibPNp.setStatus(p601tl.JQAVH.DEACTIVATE.getStatus());
            p540rl.MY3jR.eszJ2B0a(QuickViewAll.this, this.njNibPNp);
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().jAM6dcNA(this.njNibPNp);
            QuickViewAll.this.fdmP9GD.dismiss();
            QuickViewAll.this.gmzPK = net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().dUI84();
            if (QuickViewAll.this.gmzPK == null || QuickViewAll.this.gmzPK.size() <= 0) {
                QuickViewAll.this.pz7TsV.setVisibility(0);
                QuickViewAll.this.vo5p9AUA.setVisibility(8);
            } else {
                QuickViewAll.this.pz7TsV.setVisibility(8);
                QuickViewAll.this.vo5p9AUA.setVisibility(0);
            }
            QuickViewAll.this.zYD7SXW6.updateList(QuickViewAll.this.gmzPK);
            Toast.makeText(QuickViewAll.this, "Deleted Successfully", 1).show();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QuickViewAll.this.zYD7SXW6.eImdmIyv();
        }
    }

    private void pLwVUFgf() {
        new Handler().postDelayed(new GU39Hcg(), 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wF4dOnYr(String str, boolean z10, String str2, String str3, boolean z11) {
        Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            p497q7.LNd998w.rCZ0V(RkpDetection.RKP_TAG, str);
        }
        if (z10) {
            intent.putExtra(SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra(SFMiYa.SIGN_IN_TITLE, str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra(SFMiYa.SIGN_UP_TITLE, str3);
        }
        if (z11) {
            intent.putExtra("launchSignUp", true);
        }
        intent.putExtra("VERTICAL_NAME", "marketplace");
        startActivityForResult(intent, 111);
    }

    public final void dUMDR3() {
        if (p497q7.LNd998w.dhljW(this)) {
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT("updated_auto_subscription_url");
            p601tl.LNd998w.aXYSYCVY(this, p497q7.LNd998w.eszJ2B0a(this, strMO2eijT), new W7Cnq5(), p497q7.LNd998w.aXYSYCVY(new HashMap(), this), null, CJRCommonNetworkCall.MethodType.GET, null, new CJRAutomaticSubscriptionListModel(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public final void e6J7pX(Context context, CJRFrequentOrder cJRFrequentOrder, IJRPaytmDataModel iJRPaytmDataModel) {
        if (p497q7.LNd998w.dhljW(context)) {
            new net.one97.paytm.recharge.common.utils.XbU7b((Activity) context, cJRFrequentOrder.getRechargeNumber(), ((AppCompatActivity) context).getSupportFragmentManager(), null, new Bv3FS(context, cJRFrequentOrder));
        } else {
            OhhnIqrf.eszJ2B0a(QuickViewAll.class, "QuickDialogUtility.showErrorDialog");
            p601tl.N1vNRFSd.eszJ2B0a(context, "No Internet connection", "Please check your internet connection or try again");
        }
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void eeGvX4e(CJRFrequentOrder cJRFrequentOrder) {
        j22Ow9vN(this, cJRFrequentOrder, this.dNE3s);
    }

    public final void fUgw8K(IJRDataModel iJRDataModel, int i10, String str) {
        String strETQUrp = PGzD6265.eTQUrp((CJRFrequentOrder) iJRDataModel, str);
        if (TextUtils.isEmpty(strETQUrp)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("sso_token", O0DWnU.oZ7qYn(this));
        fuOP47Cb(strETQUrp, i10, map);
    }

    public final void fuOP47Cb(String str, int i10, HashMap map) {
        p601tl.LNd998w.aXYSYCVY(this, GTMLoader.pGHyP().mO2eijT("rechargeMarkAsPaidUrl"), new LNd998w(i10), map, null, CJRCommonNetworkCall.MethodType.POST, str, new CJRMarkAsPaidResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final void iKLSkMU1(StandingInstructionList standingInstructionList) {
        HashMap map = new HashMap();
        map.put(this.ytgMq, O0DWnU.oZ7qYn(this));
        map.put("Content-Type", "application/json");
        if (p497q7.LNd998w.dhljW(this)) {
            showProgressDialog(this, getResources().getString(R.string.loading));
            p601tl.LNd998w.aXYSYCVY(this, GTMLoader.pGHyP().mO2eijT("deactivateQuickPaymentUrl") + "?siId=" + standingInstructionList.getId() + "&siType=" + standingInstructionList.getType(), new VVpVRy(standingInstructionList), map, null, CJRCommonNetworkCall.MethodType.PUT, null, new DeleteQuickPayResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d A[EDGE_INSN: B:22:0x004d->B:23:0x004e BREAK  A[LOOP:0: B:10:0x0019->B:21:0x004a]] */
    public final void j22Ow9vN(Context context, CJRFrequentOrder cJRFrequentOrder, IJRPaytmDataModel iJRPaytmDataModel) {
        CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel;
        if (!(iJRPaytmDataModel instanceof CJRAutomaticSubscriptionListModel)) {
            cJRAutomaticSubscriptionItemModel = null;
            break;
        }
        CJRAutomaticSubscriptionListModel cJRAutomaticSubscriptionListModel = (CJRAutomaticSubscriptionListModel) iJRPaytmDataModel;
        if (cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList() != null && cJRFrequentOrder != null && !cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList().isEmpty()) {
            int i10 = 0;
            while (true) {
                if (i10 >= cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList().size()) {
                    cJRAutomaticSubscriptionItemModel = null;
                    break;
                }
                cJRAutomaticSubscriptionItemModel = cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList().get(i10);
                if (cJRAutomaticSubscriptionItemModel != null) {
                    String rechargeNumber = cJRAutomaticSubscriptionItemModel.getRechargeNumber();
                    String rechargeNumber2 = cJRFrequentOrder.getRechargeNumber();
                    if (!TextUtils.isEmpty(rechargeNumber2) && !TextUtils.isEmpty(rechargeNumber) && rechargeNumber2.equalsIgnoreCase(rechargeNumber)) {
                        break;
                    }
                }
                i10++;
            }
        } else {
            cJRAutomaticSubscriptionItemModel = null;
            break;
        }
        if (cJRAutomaticSubscriptionItemModel == null || !ZQB7k.rJCQt16(context)) {
            return;
        }
        ZQB7k.c1pvtY(context, cJRAutomaticSubscriptionItemModel.getSubscriptionId());
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.N1vNRFSd
    public void ksKCnVS(IJRDataModel iJRDataModel, int i10, String str) {
        if (iJRDataModel instanceof CJRFrequentOrder) {
            if (p497q7.LNd998w.dhljW(this)) {
                vuQglJb(iJRDataModel, i10, str);
            } else {
                p601tl.N1vNRFSd.eszJ2B0a(this, getString(R.string.no_connection), getString(R.string.no_internet));
            }
        }
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void kwniG(int i10) {
        String reminderDisplayName;
        IJRDataModel iJRDataModel = (IJRDataModel) this.gmzPK.get(i10);
        boolean z10 = iJRDataModel instanceof StandingInstructionList;
        String payLabel = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        boolean z11 = false;
        if (z10) {
            StandingInstructionList standingInstructionList = (StandingInstructionList) iJRDataModel;
            if (standingInstructionList.getSupportingData() != null) {
                payLabel = standingInstructionList.getSupportingData().getTagName();
            }
            reminderDisplayName = standingInstructionList.getReminderDisplayName();
        } else {
            String str = "";
            if (iJRDataModel instanceof CJRFrequentOrder) {
                CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) iJRDataModel;
                if (!TextUtils.isEmpty(cJRFrequentOrder.getPayLabel())) {
                    payLabel = cJRFrequentOrder.getPayLabel();
                }
                if (cJRFrequentOrder.getConfiguration() != null && !TextUtils.isEmpty(cJRFrequentOrder.getConfiguration().get("recharge_number"))) {
                    str = cJRFrequentOrder.getConfiguration().get("recharge_number");
                }
                CJRFrequentOrderProduct frequentOrderProduct = cJRFrequentOrder.getFrequentOrderProduct();
                if (frequentOrderProduct != null && !TextUtils.isEmpty(frequentOrderProduct.getRemindable()) && frequentOrderProduct.getRemindable().equalsIgnoreCase("2")) {
                    z11 = true;
                }
                reminderDisplayName = str;
            } else {
                reminderDisplayName = "";
                payLabel = reminderDisplayName;
            }
        }
        this.fdmP9GD = p601tl.MY3jR.wPmIc(new JQAVH(iJRDataModel, z11), payLabel, reminderDisplayName, 1);
        OhhnIqrf.eszJ2B0a(QuickViewAll.class, "onDeleteClick");
        this.fdmP9GD.show(getSupportFragmentManager().rtsRj(), (String) null);
    }

    public final boolean lMYBjm1Z(IJRDataModel iJRDataModel, QuickViewAll quickViewAll) {
        if (!(iJRDataModel instanceof RecentSendMoney)) {
            return false;
        }
        p601tl.LNd998w.dUI84(this, (RecentSendMoney) iJRDataModel);
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if ((i10 == 204 || i10 == 205) && i11 == -1) {
            if (intent.hasExtra("is_refresh_needed")) {
                intent.getBooleanExtra("is_refresh_needed", false);
            }
            if ((intent.hasExtra("is_refresh_needed") && intent.getBooleanExtra("is_refresh_needed", false)) || (intent.hasExtra("key_is_delete_automatic") && intent.getBooleanExtra("key_is_delete_automatic", false))) {
                dUMDR3();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.vskcqLTQ) {
            setResult(-1);
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.add_new_ll) {
            pLwVUFgf();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarColor(getResources().getColor(R.color.color_f3f7f8));
        setContentView(R.layout.activity_quick_view_all);
        findViewById(R.id.add_new_ll).setOnClickListener(this);
        if (getIntent().getExtras() != null) {
            ArrayList arrayList = (ArrayList) getIntent().getExtras().getSerializable("QuickPaymentList");
            this.gmzPK = arrayList;
            if (arrayList == null) {
                this.gmzPK = net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().dUI84();
            }
            List list = this.gmzPK;
            if (list == null || list.size() <= 0) {
                this.gmzPK = new ArrayList();
            } else {
                this.gmzPK.remove(0);
            }
        }
        this.vo5p9AUA = (RecyclerView) findViewById(R.id.rvViewAll);
        this.pz7TsV = (TextView) findViewById(R.id.txt_empty_view);
        this.vo5p9AUA.setLayoutManager(new LinearLayoutManager(this));
        this.zYD7SXW6 = new net.one97.paytm.quickpay.adapter.AAnYcst(this, this.gmzPK, this, this);
        List list2 = this.gmzPK;
        if (list2 == null || list2.size() <= 0) {
            this.pz7TsV.setVisibility(0);
            this.vo5p9AUA.setVisibility(8);
        } else {
            this.pz7TsV.setVisibility(8);
            this.vo5p9AUA.setVisibility(0);
            this.vo5p9AUA.setAdapter(this.zYD7SXW6);
        }
        ImageView imageView = (ImageView) findViewById(R.id.ivBackBtn);
        this.xINpNt2d = imageView;
        imageView.setOnClickListener(new N1vNRFSd());
        if (!net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().qLLw0g()) {
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().rJCQt16(true);
            new Handler().postDelayed(new XbU7b(), 900L);
        }
        dUMDR3();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Future future = this.xnFvJEz;
        if (future != null && !future.isCancelled() && !this.xnFvJEz.isDone()) {
            this.xnFvJEz.cancel(true);
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void onItemClick(View view, int i10) {
        rVVCuD(i10);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.xnFvJEz = net.one97.paytm.common.utils.MY3jR.eszJ2B0a().eLbhX59K(new Runnable() { // from class: ql.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.t6vEnjR();
            }
        });
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void pIeOLUO0(int i10) {
        p601tl.AAnYcst aAnYcstNcaY0ovd = p601tl.AAnYcst.ncaY0ovd(new HicDZW(i10), (StandingInstructionList) this.gmzPK.get(i10), getSupportFragmentManager());
        OhhnIqrf.eszJ2B0a(QuickViewAll.class, "onMoreClick");
        aAnYcstNcaY0ovd.show(getSupportFragmentManager().rtsRj(), (String) null);
    }

    public final /* synthetic */ void pJRO5() {
        List listDUI84 = net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().dUI84();
        this.gmzPK = listDUI84;
        this.zYD7SXW6 = new net.one97.paytm.quickpay.adapter.AAnYcst(this, listDUI84, this, this);
        List list = this.gmzPK;
        if (list == null || list.size() <= 0) {
            this.pz7TsV.setVisibility(0);
            this.vo5p9AUA.setVisibility(8);
            return;
        }
        this.pz7TsV.setVisibility(8);
        this.vo5p9AUA.setVisibility(0);
        this.vo5p9AUA.setAdapter(this.zYD7SXW6);
        IJRPaytmDataModel iJRPaytmDataModel = this.dNE3s;
        if (iJRPaytmDataModel != null) {
            this.zYD7SXW6.f4bPf(utI2b6(iJRPaytmDataModel));
        }
    }

    public final void rIHX3(String str, int i10) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(this.ytgMq, O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strMO2eijT + "&siId=" + str, new AAnYcst(i10), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final void rVVCuD(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) this.gmzPK.get(i10);
        if (iJRDataModel instanceof StandingInstructionList) {
            return;
        }
        lMYBjm1Z(iJRDataModel, this);
    }

    public final void rpQQ1bZ(String str, String str2, boolean z10, int i10) {
        HashMap map = new HashMap();
        map.put(this.ytgMq, O0DWnU.oZ7qYn(this));
        map.put("Content-Type", "application/json");
        String strO2Yc6s8 = GTMLoader.pGHyP().o2Yc6s8(str, str2, z10);
        if (TextUtils.isEmpty(strO2Yc6s8)) {
            return;
        }
        String strELbhX59K = p497q7.Bv3FS.eLbhX59K(this, false);
        if (!TextUtils.isEmpty(strELbhX59K) && strELbhX59K.contains("?")) {
            strO2Yc6s8 = strO2Yc6s8 + strELbhX59K.replace("?", "&");
        }
        String str3 = strO2Yc6s8;
        if (p497q7.LNd998w.dhljW(this)) {
            showProgressDialog(this, getResources().getString(R.string.loading));
            p601tl.LNd998w.aXYSYCVY(this, str3, new MY3jR(str, i10), map, null, CJRCommonNetworkCall.MethodType.PUT, null, new DeleteQuickPayResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public final /* synthetic */ void t6vEnjR() {
        net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().zPJpxWz(p540rl.MY3jR.zDWsfFRp(this), this);
        net.one97.paytm.common.utils.MY3jR.eszJ2B0a().zDWsfFRp(new Runnable() { // from class: ql.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.pJRO5();
            }
        });
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void tV9jQB5(int i10) {
        StandingInstructionList standingInstructionList = (StandingInstructionList) this.gmzPK.get(i10);
        this.fdmP9GD = p601tl.MY3jR.lF33E(new Lx1jI(standingInstructionList, i10), standingInstructionList.getSupportingData() != null ? standingInstructionList.getSupportingData().getTagName() : SFMiYa.ORDER_SUMMARY_STATUS_NULL, !standingInstructionList.isMarkedAsPaid() ? 2 : 3);
        OhhnIqrf.eszJ2B0a(QuickViewAll.class, "onMarkAsPaid");
        this.fdmP9GD.show(getSupportFragmentManager().rtsRj(), (String) null);
    }

    public final ArrayList utI2b6(IJRPaytmDataModel iJRPaytmDataModel) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (iJRPaytmDataModel != null && (iJRPaytmDataModel instanceof CJRAutomaticSubscriptionListModel)) {
            CJRAutomaticSubscriptionListModel cJRAutomaticSubscriptionListModel = (CJRAutomaticSubscriptionListModel) iJRPaytmDataModel;
            if (cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList() != null && (size = cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList().size()) > 0) {
                for (int i10 = 0; i10 < size; i10++) {
                    CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel = cJRAutomaticSubscriptionListModel.getSubscriptionModelArrayList().get(i10);
                    if (cJRAutomaticSubscriptionItemModel != null) {
                        String rechargeNumber = cJRAutomaticSubscriptionItemModel.getRechargeNumber();
                        if (!TextUtils.isEmpty(rechargeNumber)) {
                            arrayList.add(rechargeNumber);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void vuQglJb(IJRDataModel iJRDataModel, int i10, String str) {
        this.fdmP9GD = p601tl.MY3jR.lF33E(new RFQ3AA8(iJRDataModel, i10, str), SFMiYa.ORDER_SUMMARY_STATUS_NULL, 2);
        OhhnIqrf.eszJ2B0a(QuickViewAll.class, "showConfirmMarkAsPaidBottomSheet");
        this.fdmP9GD.show(getSupportFragmentManager().rtsRj(), (String) null);
    }

    @Override // net.one97.paytm.quickpay.adapter.AAnYcst.XbU7b
    public void yRhi0ouT(CJRFrequentOrder cJRFrequentOrder) {
        e6J7pX(this, cJRFrequentOrder, this.dNE3s);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements net.one97.paytm.recharge.common.utils.XbU7b.MY3jR {
        public final /* synthetic */ CJRFrequentOrder aXYSYCVY;
        public final /* synthetic */ Context eszJ2B0a;

        public Bv3FS(Context context, CJRFrequentOrder cJRFrequentOrder) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = cJRFrequentOrder;
        }

        @Override // net.one97.paytm.recharge.common.utils.XbU7b.MY3jR
        public void eLbhX59K() {
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            ZQB7k.sMxPLer(this.eszJ2B0a, "", "", "", "");
        }

        @Override // net.one97.paytm.recharge.common.utils.XbU7b.MY3jR
        public void zDWsfFRp() {
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            if (ZQB7k.rJCQt16(this.eszJ2B0a)) {
                ZQB7k.sMxPLer(this.eszJ2B0a, this.aXYSYCVY.getRechargeNumber(), this.aXYSYCVY.getProductID(), this.aXYSYCVY.getOperatorDisplayLabel(), this.aXYSYCVY.getFrequentOrderProduct().getAttributes().get("brandImage"));
            }
        }

        @Override // net.one97.paytm.recharge.common.utils.XbU7b.MY3jR
        public void aXYSYCVY() {
        }

        @Override // net.one97.paytm.recharge.common.utils.XbU7b.MY3jR
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements PaytmCommonApiListener {
        public W7Cnq5() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            QuickViewAll.this.dNE3s = iJRPaytmDataModel;
            ArrayList arrayListUtI2b6 = QuickViewAll.this.utI2b6(iJRPaytmDataModel);
            if (arrayListUtI2b6 == null || arrayListUtI2b6.isEmpty() || QuickViewAll.this.zYD7SXW6 == null) {
                return;
            }
            QuickViewAll.this.zYD7SXW6.f4bPf(arrayListUtI2b6);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
