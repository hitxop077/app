package net.one97.paytm.vipcashback.viewmodel;

import Tp.N1vNRFSd;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseTNCModal;
import net.one97.paytm.common.entity.vipcashback.MerchantCashBackMyOfferModel;
import net.one97.paytm.common.entity.vipcashback.MerchantGameItem;
import net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.viewmodel.MerchantMyOfferViewModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00158\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006$"}, d2 = {"Lnet/one97/paytm/vipcashback/viewmodel/MerchantMyOfferViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/v2/features/merchantvoucher/MY3jR;", "merchantOfferRemoteDataSource", "<init>", "(Lnet/one97/paytm/v2/features/merchantvoucher/MY3jR;)V", "Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;", "merchantGameItem", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "wsnPLH", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;)Landroidx/lifecycle/ZKBAd;", "", "url", "screenName", "", "i8UtiT", "(Ljava/lang/String;Ljava/lang/String;)V", "n40GqHTQ", "njNibPNp", "Lnet/one97/paytm/v2/features/merchantvoucher/MY3jR;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherTermsResponse;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "vY04b", "()Landroidx/lifecycle/AfGFIA;", "voucherTermsMutableLiveData", "Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseTNCModal;", "gmzPK", "mdZSo", "cashbackBaseTNCModal", "Lcom/paytm/network/model/NetworkCustomError;", "zYD7SXW6", "pRC4y", "networkCustomError", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantMyOfferViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA cashbackBaseTNCModal;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.v2.features.merchantvoucher.MY3jR merchantOfferRemoteDataSource;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA voucherTermsMutableLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA networkCustomError;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public MerchantMyOfferViewModel(net.one97.paytm.v2.features.merchantvoucher.MY3jR merchantOfferRemoteDataSource) {
        Intrinsics.checkNotNullParameter(merchantOfferRemoteDataSource, "merchantOfferRemoteDataSource");
        this.merchantOfferRemoteDataSource = merchantOfferRemoteDataSource;
        this.voucherTermsMutableLiveData = new AfGFIA();
        this.cashbackBaseTNCModal = new AfGFIA();
        this.networkCustomError = new AfGFIA();
    }

    public static final Unit ueK9oLv(MerchantMyOfferViewModel merchantMyOfferViewModel, XbU7b xbU7b) {
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof CashBackBaseTNCModal) {
                merchantMyOfferViewModel.cashbackBaseTNCModal.postValue(objEszJ2B0a);
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            AfGFIA afGFIA = merchantMyOfferViewModel.networkCustomError;
            NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) xbU7b).eszJ2B0a();
            if (networkCustomErrorEszJ2B0a == null) {
                networkCustomErrorEszJ2B0a = new NetworkCustomError();
            }
            afGFIA.postValue(networkCustomErrorEszJ2B0a);
        }
        return Unit.INSTANCE;
    }

    public static final Unit vZ7b2(MerchantMyOfferViewModel merchantMyOfferViewModel, XbU7b xbU7b) {
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof VoucherTermsResponse) {
                VoucherTermsResponse voucherTermsResponse = (VoucherTermsResponse) objEszJ2B0a;
                if (voucherTermsResponse.getStatus() == 0 && voucherTermsResponse.getTerms() != null) {
                    merchantMyOfferViewModel.voucherTermsMutableLiveData.postValue(objEszJ2B0a);
                } else if (voucherTermsResponse.getErrors() != null && voucherTermsResponse.getErrors().size() > 0) {
                    merchantMyOfferViewModel.voucherTermsMutableLiveData.postValue(objEszJ2B0a);
                }
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            AfGFIA afGFIA = merchantMyOfferViewModel.networkCustomError;
            NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) xbU7b).eszJ2B0a();
            if (networkCustomErrorEszJ2B0a == null) {
                networkCustomErrorEszJ2B0a = new NetworkCustomError();
            }
            afGFIA.postValue(networkCustomErrorEszJ2B0a);
        }
        return Unit.INSTANCE;
    }

    public final void i8UtiT(String url, String screenName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (TextUtils.isEmpty(url)) {
            return;
        }
        this.merchantOfferRemoteDataSource.aXYSYCVY(url, screenName).observeForever(new MY3jR(new Function1() { // from class: gq.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MerchantMyOfferViewModel.vZ7b2(this.njNibPNp, (XbU7b) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final AfGFIA getCashbackBaseTNCModal() {
        return this.cashbackBaseTNCModal;
    }

    public final void n40GqHTQ(String url, String screenName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (TextUtils.isEmpty(url)) {
            return;
        }
        this.merchantOfferRemoteDataSource.eszJ2B0a(url, screenName).observeForever(new MY3jR(new Function1() { // from class: gq.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MerchantMyOfferViewModel.ueK9oLv(this.njNibPNp, (XbU7b) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final AfGFIA getNetworkCustomError() {
        return this.networkCustomError;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final AfGFIA getVoucherTermsMutableLiveData() {
        return this.voucherTermsMutableLiveData;
    }

    public final ZKBAd wsnPLH(MerchantGameItem merchantGameItem) throws JSONException {
        Intrinsics.checkNotNullParameter(merchantGameItem, "merchantGameItem");
        AfGFIA afGFIA = new AfGFIA();
        String str = N1vNRFSd.eszJ2B0a.pfHToxF() + "/" + merchantGameItem.getOfferId();
        MerchantCashBackMyOfferModel merchantCashBackMyOfferModel = new MerchantCashBackMyOfferModel();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "ACCEPT_OFFER");
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, str, CommonMethods.eszJ2B0a.gOqrBax(), merchantCashBackMyOfferModel, jSONObject.toString(), afGFIA, "MerchantCashbackFragment", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
