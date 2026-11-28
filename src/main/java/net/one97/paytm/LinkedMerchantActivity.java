package net.one97.paytm;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.CJRDelinkMerchant;
import net.one97.paytm.common.entity.CJRLinkedMerchants;
import net.one97.paytm.common.entity.CJRMerchantEntity;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LinkedMerchantActivity extends PaytmActivity implements View.OnClickListener, ArqY6z, PaytmCommonApiListener {
    public ImageView dNE3s;
    public int fdmP9GD;
    public SvaBAkIt gmzPK;
    public View.OnClickListener i2VlO = new MY3jR();
    public RecyclerView njNibPNp;
    public String pz7TsV;
    public RelativeLayout vo5p9AUA;
    public String vskcqLTQ;
    public CadWAic xINpNt2d;
    public List zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (LinkedMerchantActivity.this.xINpNt2d != null) {
                    LinkedMerchantActivity.this.xINpNt2d.dismiss();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(LinkedMerchantActivity.this.pz7TsV);
                    LinkedMerchantActivity.this.xnFvJEz("yes_clicked", arrayList);
                    LinkedMerchantActivity.this.fdmP9GD();
                    LinkedMerchantActivity.this.gmzPK();
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    private void initUI() {
        this.njNibPNp = (RecyclerView) findViewById(R.id.linked_merchant_rv);
        this.vo5p9AUA = (RelativeLayout) findViewById(R.id.no_merchant_rl);
        this.gmzPK = new SvaBAkIt(this.zYD7SXW6, this, this);
        this.njNibPNp.setLayoutManager(new LinearLayoutManager(this));
        this.njNibPNp.setHasFixedSize(true);
        this.njNibPNp.setAdapter(this.gmzPK);
        ImageView imageView = (ImageView) findViewById(R.id.iv_back_arrow_lm);
        this.dNE3s = imageView;
        imageView.setOnClickListener(this);
    }

    public final void fdmP9GD() {
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.KEY_USER_SUBS_TAB_NAME_VAR, "Merchants linked with Paytm account");
        map.put(p497q7.SFMiYa.KEY_USER_SUBS_MERCH_NAME_VAR, this.pz7TsV);
        net.one97.paytm.gtm.LNd998w.jwHWK(p497q7.SFMiYa.KEY_USER_EVENT_DELINK_CLICK, map, this);
    }

    public final void gmzPK() {
        String strSgCXktTD = GTMLoader.pGHyP().sgCXktTD();
        if (URLUtil.isValidUrl(strSgCXktTD) && !TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(this))) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this, strSgCXktTD);
            HashMap map = new HashMap();
            map.put("session_token", net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
            map.put("clientId", this.vskcqLTQ);
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(LinkedMerchantActivity.class.getName()).setType(CJRCommonNetworkCall.MethodType.DELETE).setUrl(strAXYSYCVY).setRequestHeaders(map).setModel(new CJRDelinkMerchant()).setPaytmCommonApiListener(this).build();
            if (!p497q7.LNd998w.dhljW(this)) {
                sRtu3PUY(cJRCommonNetworkCallBuild, this);
            } else {
                net.one97.paytm.utils.PxxW8Q1.eLbhX59K(this, getString(R.string.please_wait));
                cJRCommonNetworkCallBuild.performNetworkRequest();
            }
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        net.one97.paytm.utils.PxxW8Q1.aXYSYCVY(this);
        if (networkCustomError.getStatusCode() != 200) {
            net.one97.paytm.utils.UvR31Td.uTIfLNK0(this, networkCustomError, LinkedMerchantActivity.class.getName(), null, false);
            return;
        }
        List list = this.zYD7SXW6;
        if (list == null || list.size() == 0) {
            this.vo5p9AUA.setVisibility(0);
            this.njNibPNp.setVisibility(8);
        }
    }

    public final /* synthetic */ void i2VlO(Context context, CJRCommonNetworkCall cJRCommonNetworkCall, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (!p497q7.LNd998w.dhljW(context)) {
            sRtu3PUY(cJRCommonNetworkCall, context);
        } else {
            net.one97.paytm.utils.PxxW8Q1.eLbhX59K(this, getString(R.string.please_wait));
            cJRCommonNetworkCall.performNetworkRequest();
        }
    }

    @Override // net.one97.paytm.ArqY6z
    public void lLajV96G(String str, String str2, int i10) {
        this.vskcqLTQ = str;
        this.fdmP9GD = i10;
        this.pz7TsV = str2;
        CadWAic cadWAic = new CadWAic(this, str2, this.i2VlO);
        this.xINpNt2d = cadWAic;
        cadWAic.setCanceledOnTouchOutside(true);
        this.xINpNt2d.show();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        net.one97.paytm.utils.PxxW8Q1.aXYSYCVY(this);
        if (iJRPaytmDataModel != null) {
            if (!(iJRPaytmDataModel instanceof CJRLinkedMerchants)) {
                if (iJRPaytmDataModel instanceof CJRDelinkMerchant) {
                    this.zYD7SXW6.remove(this.fdmP9GD);
                    this.gmzPK.notifyDataSetChanged();
                    if (this.zYD7SXW6.size() == 0) {
                        this.vo5p9AUA.setVisibility(0);
                        this.njNibPNp.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            CJRLinkedMerchants cJRLinkedMerchants = (CJRLinkedMerchants) iJRPaytmDataModel;
            if (cJRLinkedMerchants.getClients() == null) {
                this.vo5p9AUA.setVisibility(0);
                this.njNibPNp.setVisibility(8);
                return;
            }
            this.vo5p9AUA.setVisibility(8);
            this.njNibPNp.setVisibility(0);
            List<CJRMerchantEntity> clients = cJRLinkedMerchants.getClients();
            this.zYD7SXW6 = clients;
            SvaBAkIt svaBAkIt = new SvaBAkIt(clients, this, this);
            this.gmzPK = svaBAkIt;
            this.njNibPNp.setAdapter(svaBAkIt);
            this.gmzPK.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back_arrow_lm) {
            onBackPressed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_linked_merchant);
        initUI();
        xINpNt2d();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        net.one97.paytm.utils.PxxW8Q1.aXYSYCVY(this);
        super.onDestroy();
    }

    public final void sRtu3PUY(final CJRCommonNetworkCall cJRCommonNetworkCall, final Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getResources().getString(R.string.no_connection));
        builder.setMessage(context.getResources().getString(R.string.no_internet));
        builder.setPositiveButton(context.getResources().getString(R.string.network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.KeEzd6Yp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.i2VlO(context, cJRCommonNetworkCall, dialogInterface, i10);
            }
        });
        builder.show();
    }

    public final void xINpNt2d() {
        String strPv6OM = GTMLoader.pGHyP().pv6OM();
        if (URLUtil.isValidUrl(strPv6OM) && !TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(this))) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this, strPv6OM);
            HashMap map = new HashMap();
            map.put("session_token", net.one97.paytm.utils.O0DWnU.oZ7qYn(this));
            map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(LinkedMerchantActivity.class.getName()).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strAXYSYCVY).setRequestHeaders(map).setModel(new CJRLinkedMerchants()).setPaytmCommonApiListener(this).build();
            if (!p497q7.LNd998w.dhljW(this)) {
                sRtu3PUY(cJRCommonNetworkCallBuild, this);
            } else {
                net.one97.paytm.utils.PxxW8Q1.eLbhX59K(this, getString(R.string.please_wait));
                cJRCommonNetworkCallBuild.performNetworkRequest();
            }
        }
    }

    public final void xnFvJEz(String str, ArrayList arrayList) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this, "apps_linked_with_paytm", str, arrayList, null, "/apps_linked_with_paytm", "oauth", null);
    }
}
