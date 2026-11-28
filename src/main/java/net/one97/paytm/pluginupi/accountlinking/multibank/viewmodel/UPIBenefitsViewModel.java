package net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel;

import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/UPIBenefitsViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "mCommonRepository", "LAk/MY3jR;", "mSelectBankRepo", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;LAk/MY3jR;)V", "", "q621agW", "()V", "Landroid/content/Context;", "mContext", "Lorg/json/JSONArray;", "mdZSo", "(Landroid/content/Context;)Lorg/json/JSONArray;", "", "isBackPress", "wsnPLH", "(Z)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/N1vNRFSd;", "vo5p9AUA", "LAk/MY3jR;", "Landroidx/lifecycle/AfGFIA;", "Ltk/MY3jR;", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "_state", "Landroidx/lifecycle/ZKBAd;", "zYD7SXW6", "Landroidx/lifecycle/ZKBAd;", "pRC4y", "()Landroidx/lifecycle/ZKBAd;", "state", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIBenefitsViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA _state;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final N1vNRFSd mCommonRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Ak.MY3jR mSelectBankRepo;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ZKBAd state;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            List<String> listEmptyList;
            UPIBenefitsViewModel.this._state.setValue(tk.MY3jR.AAnYcst.eszJ2B0a);
            if (sFMiYa instanceof UpiMultiPspAvailabilityModel) {
                UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel = (UpiMultiPspAvailabilityModel) sFMiYa;
                if (StringsKt.equals("success", upiMultiPspAvailabilityModel.getStatus(), true) && StringsKt.equals("0", upiMultiPspAvailabilityModel.getRespCode(), true)) {
                    UpiAvailabilityRespDetails response = upiMultiPspAvailabilityModel.getResponse();
                    if (response != null && response.isUpiUser()) {
                        UPIBenefitsViewModel.this._state.setValue(tk.MY3jR.XbU7b.eszJ2B0a);
                        return;
                    }
                    UpiAvailabilityRespDetails response2 = upiMultiPspAvailabilityModel.getResponse();
                    List<String> prefferedPspList = response2 != null ? response2.getPrefferedPspList() : null;
                    if (prefferedPspList == null || prefferedPspList.isEmpty()) {
                        UPIBenefitsViewModel.this._state.setValue(new tk.MY3jR.N1vNRFSd(CollectionsKt.emptyList()));
                        return;
                    }
                    AfGFIA afGFIA = UPIBenefitsViewModel.this._state;
                    UpiAvailabilityRespDetails response3 = upiMultiPspAvailabilityModel.getResponse();
                    if (response3 == null || (listEmptyList = response3.getPrefferedPspList()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    afGFIA.setValue(new tk.MY3jR.N1vNRFSd(listEmptyList));
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UPIBenefitsViewModel.this._state.setValue(tk.MY3jR.AAnYcst.eszJ2B0a);
        }
    }

    public UPIBenefitsViewModel(N1vNRFSd mCommonRepository, Ak.MY3jR mSelectBankRepo) {
        Intrinsics.checkNotNullParameter(mCommonRepository, "mCommonRepository");
        Intrinsics.checkNotNullParameter(mSelectBankRepo, "mSelectBankRepo");
        this.mCommonRepository = mCommonRepository;
        this.mSelectBankRepo = mSelectBankRepo;
        AfGFIA afGFIA = new AfGFIA();
        this._state = afGFIA;
        this.state = afGFIA;
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final ZKBAd getState() {
        return this.state;
    }

    public final void q621agW() {
        this._state.setValue(tk.MY3jR.LNd998w.eszJ2B0a);
        this.mCommonRepository.uTIfLNK0(new MY3jR(), "", "");
    }

    public final void wsnPLH(boolean isBackPress) {
        if (!UpiGTMLoader.pv6OM().vOPeUOp() || this.mCommonRepository.osx7Pl0E()) {
            this._state.setValue(new p600tk.MY3jR.C2266MY3jR(isBackPress));
            return;
        }
        int iOsx7Pl0E = this.mSelectBankRepo.osx7Pl0E();
        long jDUI84 = this.mSelectBankRepo.dUI84();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        if (!(iOsx7Pl0E == 0 && jDUI84 == 0) && (iOsx7Pl0E >= 2 || TimeUnit.SECONDS.toDays(seconds - jDUI84) <= 0)) {
            this._state.setValue(new p600tk.MY3jR.C2266MY3jR(isBackPress));
        } else {
            this._state.setValue(new tk.MY3jR.RFQ3AA8(isBackPress));
        }
    }

    public final JSONArray mdZSo(Context mContext) throws JSONException {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        JSONArray jSONArray = new JSONArray();
        int iAB0u11 = UpiGTMLoader.pv6OM().aB0u11();
        List listWtGiK9b = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().wtGiK9b(mContext);
        if (iAB0u11 != 0 && !listWtGiK9b.isEmpty()) {
            int i10 = 0;
            for (Object obj : CollectionsKt.take(listWtGiK9b, Math.min(iAB0u11, listWtGiK9b.size()))) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ifsc", (String) obj);
                jSONObject.put("source", vCeOCsg.jPZt);
                jSONArray.put(jSONObject);
                i10 = i11;
            }
        }
        return jSONArray;
    }
}
