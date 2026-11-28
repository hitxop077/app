package p333kq;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.GzipUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.PGzD6265;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.Bv3FS;
import p497q7.LNd998w;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RFQ3AA8 extends HicDZW {
    public static final String gmzPK = "RFQ3AA8";
    public RecyclerView njNibPNp;
    public int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RecyclerView.GU39Hcg {
        public List njNibPNp;
        public StoreFrontGAHandler vo5p9AUA;

        public AAnYcst(List list, StoreFrontGAHandler storeFrontGAHandler) {
            this.njNibPNp = list;
            this.vo5p9AUA = storeFrontGAHandler;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            List list = this.njNibPNp;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return ViewHolderFactory.getViewType(((View) this.njNibPNp.get(i10)).getType());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
            ((SFBaseViewHolder) gMtmhHQ).bind((View) this.njNibPNp.get(i10), null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return ViewHolderFactory.getViewHolder(viewGroup, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), null, this.vo5p9AUA);
        }
    }

    private void catQJwg() {
        String strXaBTL6e;
        try {
            if (this.vo5p9AUA == 321) {
                strXaBTL6e = GTMLoader.pGHyP().xaBTL6e();
            } else {
                String strTF6en9aP = GTMLoader.pGHyP().tF6en9aP();
                if (TextUtils.isEmpty(strTF6en9aP)) {
                    return;
                }
                if (this.vo5p9AUA == 123) {
                    strXaBTL6e = strTF6en9aP + "wallet-bank-post-transaction-deals";
                } else {
                    strXaBTL6e = strTF6en9aP + "post-transaction-deals-entertainment";
                }
            }
            String str = strXaBTL6e + Bv3FS.eLbhX59K(getActivity(), true);
            if (str != null && !TextUtils.isEmpty(str) && URLUtil.isValidUrl(str)) {
                String strMK94T = PGzD6265.mK94T(getActivity(), "PG page", "Summary Page");
                HashMap mapZgyCN88q = LNd998w.zgyCN88q();
                if (LNd998w.dhljW(getActivity())) {
                    p601tl.LNd998w.aXYSYCVY(getContext(), str, new MY3jR(), mapZgyCN88q, null, CJRCommonNetworkCall.MethodType.POST, strMK94T, new CJRHomePageV2(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = new RecyclerView(getContext());
        this.vo5p9AUA = getArguments().getInt("deal_type", 123);
        catQJwg();
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.njNibPNp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {

        /* JADX INFO: renamed from: kq.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1530MY3jR implements Runnable {
            public final /* synthetic */ AAnYcst njNibPNp;

            public RunnableC1530MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // java.lang.Runnable
            public void run() {
                RFQ3AA8.this.njNibPNp.setLayoutManager(new LinearLayoutManager(RFQ3AA8.this.getContext()));
                RFQ3AA8.this.njNibPNp.setAdapter(this.njNibPNp);
            }
        }

        public MY3jR() {
        }

        public final /* synthetic */ Unit aXYSYCVY(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                SanitizedResponseModel sanitizedResponse = SFInterface.INSTANCE.getSanitizedResponse((HomeResponse) new Gson().fromJson(GzipUtils.convertString(GzipUtils.convertReader(iJRPaytmDataModel.getNetworkResponse().data)), HomeResponse.class), false);
                RFQ3AA8.this.njNibPNp.post(new RunnableC1530MY3jR(new AAnYcst(sanitizedResponse.getRvWidgets(), sanitizedResponse.getGaListener())));
                return null;
            } catch (Exception e10) {
                String str = RFQ3AA8.gmzPK;
                e10.getMessage();
                return null;
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(final IJRPaytmDataModel iJRPaytmDataModel) {
            if (RFQ3AA8.this.getActivity() == null || RFQ3AA8.this.getActivity().isFinishing() || !RFQ3AA8.this.isAdded() || RFQ3AA8.this.isDetached() || !(iJRPaytmDataModel instanceof CJRHomePageV2) || new CJRHomePageV2().getErrorMsg() != null) {
                return;
            }
            com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: kq.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.aXYSYCVY(iJRPaytmDataModel);
                }
            });
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
