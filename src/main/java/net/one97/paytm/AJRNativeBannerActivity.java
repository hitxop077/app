package net.one97.paytm;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.common.entity.flightticket.CJRTnCModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRNativeBannerActivity extends CJRActionBarBaseActivity implements PaytmCommonApiListener {
    public ActionBar cYUiV;
    public TextView fhDfH;
    public TextView lMYBjm1Z;
    public CJRHomePageItem pLwVUFgf;
    public RelativeLayout v89owQ;
    public TextView w8CBmK;
    public ImageView x7Pg0Y;
    public TextView xKNXp;
    public ProgressBar yTL1Gt;

    private void pShAnnp() {
        this.x7Pg0Y = (ImageView) findViewById(R.id.banner_image);
        this.lMYBjm1Z = (TextView) findViewById(R.id.banner_promo_code);
        this.fhDfH = (TextView) findViewById(R.id.teamsHeading);
        this.xKNXp = (TextView) findViewById(R.id.bannerDes);
        this.w8CBmK = (TextView) findViewById(R.id.banner_promo_static);
        this.yTL1Gt = (ProgressBar) findViewById(R.id.bannerProgressBar);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.bookNowView);
        this.v89owQ = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.pnM8H(view);
            }
        });
    }

    public final void fl0uGCpi() {
        String altImageUrl;
        if (TextUtils.isEmpty(this.pLwVUFgf.getImageUrl())) {
            altImageUrl = !TextUtils.isEmpty(this.pLwVUFgf.getAltImageUrl()) ? this.pLwVUFgf.getAltImageUrl() : null;
        } else {
            altImageUrl = this.pLwVUFgf.getImageUrl();
        }
        if (!TextUtils.isEmpty(altImageUrl)) {
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(getApplicationContext()).pIeOLUO0(altImageUrl).oFBLnx7(this.x7Pg0Y);
        }
        this.lMYBjm1Z.setText(this.pLwVUFgf.getName());
        nQhc4EwB();
    }

    public final void gYrer6() {
        this.pLwVUFgf = (CJRHomePageItem) getIntent().getSerializableExtra(p497q7.SFMiYa.INTENT_EXTRA_PROMO_INFO);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        this.yTL1Gt.setVisibility(8);
        Toast.makeText(this, "Error", 0).show();
    }

    public void jbJcSKo(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strReplace = (String) it2.next();
            if (!TextUtils.isEmpty(strReplace) && !TextUtils.isEmpty(strReplace.trim())) {
                if (strReplace.contains("<br>")) {
                    strReplace = strReplace.replace("<br>", "");
                }
                sb2.append(strReplace);
                sb2.append("\n\n");
            }
        }
        this.xKNXp.setText(sb2.toString());
    }

    public final void lCjgB6Qn(CJRTnCModel cJRTnCModel) {
        String[] strArrSplit;
        if (cJRTnCModel == null || TextUtils.isEmpty(cJRTnCModel.getTerms().trim()) || (strArrSplit = cJRTnCModel.getTerms().split("<br>")) == null || strArrSplit.length <= 0) {
            return;
        }
        jbJcSKo(Arrays.asList(strArrSplit));
    }

    public final void nQhc4EwB() {
        this.yTL1Gt.setVisibility(0);
        String strDSqtT = GTMLoader.pGHyP().dSqtT();
        if (TextUtils.isEmpty(this.pLwVUFgf.getName()) || TextUtils.isEmpty(strDSqtT)) {
            return;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(getApplicationContext()).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName(p497q7.SFMiYa.SCREEN_NAME_NATIVE_BANNER).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(String.format(strDSqtT, this.pLwVUFgf.getName())).setModel(new CJRTnCModel()).setPaytmCommonApiListener(this).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        this.yTL1Gt.setVisibility(8);
        if (iJRPaytmDataModel instanceof CJRTnCModel) {
            lCjgB6Qn((CJRTnCModel) iJRPaytmDataModel);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_native_banner);
        gYrer6();
        pShAnnp();
        fl0uGCpi();
        sKXAQ1t();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setEditViewVisibility(false);
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    public final /* synthetic */ void pnM8H(View view) {
        String url = this.pLwVUFgf.getURL();
        if (!TextUtils.isEmpty(url)) {
            CJRHomePageItem cJRHomePageItemIvfTYNl = net.one97.paytm.utils.XbU7b.ivfTYNl(this, url.trim());
            net.one97.paytm.utils.H8UuVVi.rJCQt16(this, cJRHomePageItemIvfTYNl.getURLType(), cJRHomePageItemIvfTYNl, null, 0, null, false, null, null);
        }
        finish();
    }

    public final void sKXAQ1t() {
        String name;
        this.cYUiV = getSupportActionBar();
        CJRHomePageItem cJRHomePageItem = this.pLwVUFgf;
        if (cJRHomePageItem != null) {
            if (cJRHomePageItem.getTitle() == null || TextUtils.isEmpty(this.pLwVUFgf.getTitle().trim())) {
                name = this.pLwVUFgf.getName() != null ? this.pLwVUFgf.getName() : "";
            } else {
                name = this.pLwVUFgf.getTitle();
            }
            setTitle(name);
        }
        this.cYUiV.eImdmIyv(false);
        qfNLGfG(true);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }
}
