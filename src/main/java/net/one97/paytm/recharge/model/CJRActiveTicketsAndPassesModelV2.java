package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRActiveTicketsAndPassesModelV2;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "MUMBAI_METRO", "Lnet/one97/paytm/recharge/model/CJRActiveTicketsAndPassesModel;", "getMUMBAI_METRO", "()Lnet/one97/paytm/recharge/model/CJRActiveTicketsAndPassesModel;", "setMUMBAI_METRO", "(Lnet/one97/paytm/recharge/model/CJRActiveTicketsAndPassesModel;)V", "DELHI_METRO", "getDELHI_METRO", "setDELHI_METRO", "HYDERABAD_METRO", "getHYDERABAD_METRO", "setHYDERABAD_METRO", "isMultiActiveTicketsAvailable", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRActiveTicketsAndPassesModelV2 extends IJRPaytmDataModel {

    @SerializedName("DELHI_METRO")
    private CJRActiveTicketsAndPassesModel DELHI_METRO;

    @SerializedName("HYDERABAD_METRO")
    private CJRActiveTicketsAndPassesModel HYDERABAD_METRO;

    @SerializedName("MUMBAI_METRO")
    private CJRActiveTicketsAndPassesModel MUMBAI_METRO;

    public final CJRActiveTicketsAndPassesModel getDELHI_METRO() {
        return this.DELHI_METRO;
    }

    public final CJRActiveTicketsAndPassesModel getHYDERABAD_METRO() {
        return this.HYDERABAD_METRO;
    }

    public final CJRActiveTicketsAndPassesModel getMUMBAI_METRO() {
        return this.MUMBAI_METRO;
    }

    public final boolean isMultiActiveTicketsAvailable() {
        CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel = this.DELHI_METRO;
        if (cJRActiveTicketsAndPassesModel == null) {
            return false;
        }
        Intrinsics.checkNotNull(cJRActiveTicketsAndPassesModel);
        List<CJRActiveMetroTicketModel> tickets = cJRActiveTicketsAndPassesModel.getTickets();
        if (tickets == null || tickets.isEmpty()) {
            CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel2 = this.DELHI_METRO;
            Intrinsics.checkNotNull(cJRActiveTicketsAndPassesModel2);
            List<CJRActiveMetroTicketModel> passes = cJRActiveTicketsAndPassesModel2.getPasses();
            if (passes == null || passes.isEmpty()) {
                return false;
            }
        }
        CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel3 = this.MUMBAI_METRO;
        if (cJRActiveTicketsAndPassesModel3 == null) {
            return false;
        }
        Intrinsics.checkNotNull(cJRActiveTicketsAndPassesModel3);
        List<CJRActiveMetroTicketModel> tickets2 = cJRActiveTicketsAndPassesModel3.getTickets();
        if (tickets2 != null && !tickets2.isEmpty()) {
            return true;
        }
        CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel4 = this.MUMBAI_METRO;
        Intrinsics.checkNotNull(cJRActiveTicketsAndPassesModel4);
        List<CJRActiveMetroTicketModel> passes2 = cJRActiveTicketsAndPassesModel4.getPasses();
        return (passes2 == null || passes2.isEmpty()) ? false : true;
    }

    public final void setDELHI_METRO(CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel) {
        this.DELHI_METRO = cJRActiveTicketsAndPassesModel;
    }

    public final void setHYDERABAD_METRO(CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel) {
        this.HYDERABAD_METRO = cJRActiveTicketsAndPassesModel;
    }

    public final void setMUMBAI_METRO(CJRActiveTicketsAndPassesModel cJRActiveTicketsAndPassesModel) {
        this.MUMBAI_METRO = cJRActiveTicketsAndPassesModel;
    }
}
