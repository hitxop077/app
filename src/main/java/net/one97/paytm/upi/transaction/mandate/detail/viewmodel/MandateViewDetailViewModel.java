package net.one97.paytm.upi.transaction.mandate.detail.viewmodel;

import Io.MandateItem;
import Io.MandateTimeLineResponse;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.YcaGN;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import p746yj.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00130\f¢\u0006\u0004\b\u0014\u0010\u0010J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u0011j\b\u0012\u0004\u0012\u00020\u001e`\u00130\u001d0\f¢\u0006\u0004\b\u001f\u0010\u0010J\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001cJ\r\u0010!\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001a¢\u0006\u0004\b&\u0010\u001cJ\r\u0010'\u001a\u00020\u001a¢\u0006\u0004\b'\u0010\u001cJ\r\u0010(\u001a\u00020\u001a¢\u0006\u0004\b(\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R*\u00102\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00130/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00107\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R0\u0010<\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u0011j\b\u0012\u0004\u0012\u00020\u001e`\u00130\u001d0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101¨\u0006="}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/detail/viewmodel/MandateViewDetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "LIo/HicDZW;", "mandateItem", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "upiProfileRepository", "LHo/AAnYcst;", "mandateRepository", "<init>", "(Landroid/app/Application;LIo/HicDZW;Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;LHo/AAnYcst;)V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/pluginupi/common/utils/YcaGN;", "Lnet/one97/paytm/pluginupi/common/model/LksRT6;", "vZ7b2", "()Landroidx/lifecycle/ZKBAd;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "mdZSo", "pRC4y", "()LIo/HicDZW;", "", "vY04b", "()Ljava/lang/String;", "", "hk3cm", "()V", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "LIo/VVpVRy;", "ueK9oLv", "wsnPLH", "n40GqHTQ", "type", "LHj/Lx1jI;", "i8UtiT", "(Ljava/lang/String;)LHj/Lx1jI;", "pYrsb", "t6NhO2", "p5ixf7A", "njNibPNp", "LIo/HicDZW;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "gmzPK", "LHo/AAnYcst;", "Landroidx/lifecycle/AfGFIA;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "mandateDetailList", "xINpNt2d", "upiProfileModel", "fdmP9GD", "Lnet/one97/paytm/pluginupi/common/model/LksRT6;", "upiProfileDefaultBank", "vskcqLTQ", "Landroid/app/Application;", "mApplication", "pz7TsV", "timelineLD", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateViewDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LksRT6 upiProfileDefaultBank;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Ho.AAnYcst mandateRepository;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final MandateItem mandateItem;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA timelineLD;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final GU39Hcg upiProfileRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Application mApplication;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final AfGFIA upiProfileModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA mandateDetailList;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ho.AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateTimeLineResponse) {
                MandateTimeLineResponse mandateTimeLineResponse = (MandateTimeLineResponse) response;
                if (Hj.MY3jR.FAILURE.equals(mandateTimeLineResponse.getStatus())) {
                    MandateViewDetailViewModel.this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateTimeLineResponse.getResponseCode()), false, 10, null));
                } else if (mandateTimeLineResponse.getTimeLine() != null) {
                    MandateViewDetailViewModel.this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, mandateTimeLineResponse.getTimeLine(), null, false, 12, null));
                } else {
                    MandateViewDetailViewModel.this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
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
                MandateViewDetailViewModel.this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                MandateViewDetailViewModel.this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandateViewDetailViewModel(Application application, MandateItem mandateItem, GU39Hcg upiProfileRepository, Ho.AAnYcst mandateRepository) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(mandateRepository, "mandateRepository");
        this.mandateItem = mandateItem;
        this.upiProfileRepository = upiProfileRepository;
        this.mandateRepository = mandateRepository;
        this.mandateDetailList = new AfGFIA();
        this.upiProfileModel = new AfGFIA();
        this.mApplication = getApplication();
        hk3cm();
        this.timelineLD = new AfGFIA();
    }

    public final void hk3cm() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mandateItem);
        ArrayList arrayList2 = new ArrayList();
        List<String> operationsAllowed = this.mandateItem.getOperationsAllowed();
        if (operationsAllowed != null) {
            for (String str : operationsAllowed) {
                if (!Intrinsics.areEqual(str, "UPDATE_ALLOWED")) {
                    arrayList2.add(str);
                }
            }
        }
        arrayList.add(arrayList2);
        this.mandateDetailList.setValue(arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Hj.Lx1jI i8UtiT(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1740166113:
                if (type.equals("PAUSE_ALLOWED")) {
                    return Hj.Lx1jI.PAUSE;
                }
                return null;
            case 7047186:
                if (type.equals("UPDATE_ALLOWED")) {
                    return Hj.Lx1jI.UPDATE;
                }
                return null;
            case 865816783:
                if (type.equals("REVOKE_ALLOWED")) {
                    return Hj.Lx1jI.CANCEL;
                }
                return null;
            case 1068818982:
                if (type.equals("UNPAUSE_ALLOWED")) {
                    return Hj.Lx1jI.RESUME;
                }
                return null;
            default:
                return null;
        }
    }

    public final ZKBAd mdZSo() {
        return this.mandateDetailList;
    }

    public final void n40GqHTQ() {
        LksRT6 lksRT6 = this.upiProfileDefaultBank;
        if (lksRT6 == null) {
            Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new AAnYcst(), "", "");
            return;
        }
        AfGFIA afGFIA = this.upiProfileModel;
        YcaGN.MY3jR mY3jR = YcaGN.ivfTYNl;
        Intrinsics.checkNotNull(lksRT6);
        afGFIA.setValue(YcaGN.MY3jR.osx7Pl0E(mY3jR, lksRT6, false, 2, null));
    }

    public final void p5ixf7A() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.mApplication.getApplicationContext(), "", "Scheduled_mandate_view_details_back_arrow_clicked", "/mt_upi_automatic_payments", "", "", "");
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final MandateItem getMandateItem() {
        return this.mandateItem;
    }

    public final void pYrsb() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.mApplication.getApplicationContext(), "", "Scheduled_mandate_UMN_copy_clicked", "/mt_upi_automatic_payments", "", "", "");
    }

    public final void t6NhO2() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.mApplication.getApplicationContext(), "", "Scheduled_mandate_UPI_refno_clikced", "/mt_upi_automatic_payments", "", "", "");
    }

    public final ZKBAd ueK9oLv() {
        return this.timelineLD;
    }

    public final String vY04b() {
        String state = this.mandateItem.getState();
        Hj.N1vNRFSd n1vNRFSd = Hj.N1vNRFSd.FAILED_EXECUTION_EXPIRED;
        if (!Intrinsics.areEqual(state, n1vNRFSd.getStatus())) {
            Hj.N1vNRFSd n1vNRFSd2 = Hj.N1vNRFSd.FAILED_EXECUTION_ACTIVE;
            if (!Intrinsics.areEqual(state, n1vNRFSd2.getStatus()) && !Intrinsics.areEqual(state, Hj.N1vNRFSd.FAILED_CREATE.getStatus()) && !Intrinsics.areEqual(state, Hj.N1vNRFSd.FAILED_REVOKE_ACTIVE.getStatus()) && !Intrinsics.areEqual(state, n1vNRFSd.getStatus()) && !Intrinsics.areEqual(state, n1vNRFSd2.getStatus())) {
                if (Intrinsics.areEqual(state, Hj.N1vNRFSd.CANCELLED.getStatus())) {
                    if (this.mandateItem.checkIsIpoTxn()) {
                        String string = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_cancelled);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    String string2 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_cancelled);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                if (Intrinsics.areEqual(state, Hj.N1vNRFSd.ACTIVE.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.COMPLETED.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.DEEMED.getStatus())) {
                    if (this.mandateItem.checkIsIpoTxn()) {
                        String string3 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_successful);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return string3;
                    }
                    String string4 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_successful);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
                if (Intrinsics.areEqual(state, Hj.N1vNRFSd.EXPIRED.getStatus())) {
                    if (this.mandateItem.checkIsIpoTxn()) {
                        String string5 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_expired);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        return string5;
                    }
                    String string6 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_expired);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    return string6;
                }
                if (Intrinsics.areEqual(state, Hj.N1vNRFSd.PENDING_CANCELLATION.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.PENDING_DECLINE.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.PENDING_EXECUTE.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.PENDING_UPDATE.getStatus()) || Intrinsics.areEqual(state, Hj.N1vNRFSd.PENDING_CREATE.getStatus())) {
                    if (this.mandateItem.checkIsIpoTxn()) {
                        String string7 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_pending);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        return string7;
                    }
                    String string8 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_pending);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    return string8;
                }
                if (Intrinsics.areEqual(state, Hj.N1vNRFSd.PAUSED.getStatus())) {
                    if (this.mandateItem.checkIsIpoTxn()) {
                        String string9 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_paused);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        return string9;
                    }
                    String string10 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_paused);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    return string10;
                }
                if (this.mandateItem.checkIsIpoTxn()) {
                    String string11 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_pending);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    return string11;
                }
                String string12 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_pending);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                return string12;
            }
        }
        if (this.mandateItem.checkIsIpoTxn()) {
            String string13 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_failed);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            return string13;
        }
        String string14 = this.mApplication.getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_failed);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        return string14;
    }

    public final ZKBAd vZ7b2() {
        return this.upiProfileModel;
    }

    public final void wsnPLH() {
        if (this.mandateItem.getTimeLineList() == null) {
            if (!Gyx10a.sVizei(this.mApplication)) {
                this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.HicDZW.eszJ2B0a, false, 10, null));
                return;
            } else {
                this.timelineLD.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
                this.mandateRepository.ivfTYNl(this.mandateItem.getUmn(), new MY3jR());
                return;
            }
        }
        this.mandateItem.setTimeLineList(null);
        ArrayList arrayList = (ArrayList) this.mandateDetailList.getValue();
        if (arrayList != null) {
            arrayList.set(0, this.mandateItem);
        }
        AfGFIA afGFIA = this.mandateDetailList;
        Intrinsics.checkNotNull(arrayList);
        afGFIA.setValue(arrayList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            MandateViewDetailViewModel.this.upiProfileModel.setValue(YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }
    }
}
