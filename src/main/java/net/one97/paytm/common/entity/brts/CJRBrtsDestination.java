package net.one97.paytm.common.entity.brts;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBrtsDestination extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("typeOfBus")
    private ArrayList<String> mBusTypes;

    @SerializedName("destinationId")
    private String mDestinationId;

    @SerializedName("destinationName")
    private String mDestinationName;

    @SerializedName("routeInfoList")
    private ArrayList<CJRBrtsRoute> routeInfoList;

    public boolean equals(Object obj) {
        return this.mDestinationName.equals(((CJRBrtsDestination) obj).getDestinationName());
    }

    public ArrayList<String> getBusTypes() {
        return this.mBusTypes;
    }

    public String getDestinationId() {
        return this.mDestinationId;
    }

    public String getDestinationName() {
        return this.mDestinationName;
    }

    public ArrayList<CJRBrtsRoute> getRouteInfoList() {
        return this.routeInfoList;
    }

    public int hashCode() {
        return this.mDestinationName.hashCode();
    }

    public void setDestinationName(String str) {
        this.mDestinationName = str;
    }

    public void setRouteInfoList(ArrayList<CJRBrtsRoute> arrayList) {
        this.routeInfoList = arrayList;
    }

    public void setmDestinationId(String str) {
        this.mDestinationId = str;
    }
}
