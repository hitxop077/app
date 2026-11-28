package net.one97.paytm.upi.transaction.mandate.timeline;

import Ho.AAnYcst;
import Io.MandateTimeLineResponse;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R&\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/timeline/MandatePaymentDetailsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "", "LIo/VVpVRy;", "wsnPLH", "()Landroidx/lifecycle/ZKBAd;", "", "umn", "", "q621agW", "(Ljava/lang/String;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "vo5p9AUA", "LHo/AAnYcst;", "mandateRepository", "Landroidx/lifecycle/AfGFIA;", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "timelineLD", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandatePaymentDetailsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA timelineLD;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AAnYcst mandateRepository;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateTimeLineResponse) {
                MandateTimeLineResponse mandateTimeLineResponse = (MandateTimeLineResponse) response;
                if (Hj.MY3jR.FAILURE.equals(mandateTimeLineResponse.getStatus())) {
                    MandatePaymentDetailsViewModel.this.timelineLD.setValue(new GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateTimeLineResponse.getResponseCode()), false, 10, null));
                } else if (mandateTimeLineResponse.getTimeLine() != null) {
                    MandatePaymentDetailsViewModel.this.timelineLD.setValue(new GU39Hcg(Bv3FS.SUCCESS, mandateTimeLineResponse.getTimeLine(), null, false, 12, null));
                } else {
                    MandatePaymentDetailsViewModel.this.timelineLD.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                MandatePaymentDetailsViewModel.this.timelineLD.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                MandatePaymentDetailsViewModel.this.timelineLD.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandatePaymentDetailsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        AAnYcst aAnYcstAXYSYCVY = Rn.MY3jR.aXYSYCVY(app2);
        Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
        this.mandateRepository = aAnYcstAXYSYCVY;
        this.timelineLD = new AfGFIA();
    }

    public final void q621agW(String umn) {
        Intrinsics.checkNotNullParameter(umn, "umn");
        if (!Gyx10a.sVizei(this.app)) {
            this.timelineLD.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.HicDZW.eszJ2B0a, false, 10, null));
        } else {
            this.timelineLD.setValue(new GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
            this.mandateRepository.ivfTYNl(umn, new MY3jR());
        }
    }

    public final ZKBAd wsnPLH() {
        return this.timelineLD;
    }
}
