package p411nc;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Bv3FS extends AAnYcst {
    private static final long serialVersionUID = 1;

    @SerializedName("superCashGameV4List")
    private ArrayList<Jg4Z0Io9> myOffers;

    @SerializedName("campaignData")
    private ArrayList<MY3jR> newOffers;

    public static long getSerialVersionUID() {
        return 1L;
    }

    public ArrayList<MY3jR> getCampaigns() {
        return this.newOffers;
    }

    public ArrayList<Jg4Z0Io9> getMyOffers() {
        return this.myOffers;
    }

    public ArrayList<MY3jR> getNewOffers() {
        return this.newOffers;
    }

    public void setData(ArrayList<MY3jR> arrayList) {
        this.newOffers = arrayList;
    }

    public void setMyOffers(ArrayList<Jg4Z0Io9> arrayList) {
        this.myOffers = arrayList;
    }

    public void setNewOffers(ArrayList<MY3jR> arrayList) {
        this.newOffers = arrayList;
    }
}
