package p562sd;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import net.one97.paytm.LV4CzgpJ;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.widget.EditView;
import p497q7.JmXmcSi;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class RFQ3AA8 extends HicDZW implements PaytmCommonApiListener, LV4CzgpJ, EditView.AAnYcst {
    public ProgressBar gmzPK;
    public final String njNibPNp = "FJRMainBaseFragment";
    public CJRCatalog vo5p9AUA;
    public RelativeLayout zYD7SXW6;

    public void catQJwg() {
        H8UuVVi.n84TFkA9();
    }

    public final boolean fNlKEW8(String str) {
        if (str != null) {
            return str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_PAY) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_LIFAFA) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_PASSBOOK) || str.equalsIgnoreCase("wallet-addmoney") || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_ACCEPT_PAYMENT) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_NEARBY) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_MONEY_TRANSFER) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_UPI) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_WALLET_KYC);
        }
        return false;
    }

    public final /* synthetic */ void k1LND7E1(JmXmcSi jmXmcSi, CJRCommonNetworkCall cJRCommonNetworkCall, View view) {
        jmXmcSi.cancel();
        if (LNd998w.dhljW(getActivity())) {
            cJRCommonNetworkCall.performNetworkRequest();
        } else {
            lF33E(cJRCommonNetworkCall);
        }
    }

    public void lF33E(final CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (getActivity() == null || isDetached()) {
            return;
        }
        final JmXmcSi jmXmcSi = new JmXmcSi(getActivity());
        jmXmcSi.setTitle(getResources().getString(R.string.no_connection));
        jmXmcSi.zDWsfFRp(getResources().getString(R.string.no_internet));
        jmXmcSi.eLbhX59K(-3, getResources().getString(R.string.network_retry_yes), new View.OnClickListener() { // from class: sd.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.k1LND7E1(jmXmcSi, cJRCommonNetworkCall, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (getArguments() == null || getArguments().getSerializable("CACHED_CATALOG_DATA") == null) {
            return;
        }
        this.vo5p9AUA = (CJRCatalog) getArguments().getSerializable("CACHED_CATALOG_DATA");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    public void mEx3H(String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3) {
        if (getActivity() != null && !isDetached()) {
            if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(YXAkFhvmrjl.PABdgewpjRn)) {
                if (this.gmzPK != null && !fNlKEW8(str)) {
                    this.gmzPK.setVisibility(0);
                }
                H8UuVVi.rJCQt16(getActivity(), str, iJRDataModel, str2, i10, arrayList, z10, str3, null);
            }
        }
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void cC1u7(String str) {
    }

    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
    }

    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
    }
}
