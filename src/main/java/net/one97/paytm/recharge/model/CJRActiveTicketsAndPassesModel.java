package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRActiveTicketsAndPassesModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("passes")
    private List<CJRActiveMetroTicketModel> passes;

    @SerializedName("tickets")
    private List<CJRActiveMetroTicketModel> tickets;

    public List<CJRActiveMetroTicketModel> getPasses() {
        return this.passes;
    }

    public List<CJRActiveMetroTicketModel> getTickets() {
        return this.tickets;
    }
}
