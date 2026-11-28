package net.one97.paytm.common.entity.brts;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBrtsRoute extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("destinationInfoList")
    private ArrayList<CJRBrtsDestination> mDestinationList;

    @SerializedName("destinations")
    private ArrayList<CJRBrtsDestination> mDestinations;

    @SerializedName("routeId")
    private String mRouteId;

    @SerializedName("routeName")
    private String mRouteName;

    @SerializedName("sourceId")
    private String sourceId;

    @SerializedName("sourceName")
    private String sourceName;

    public ArrayList<CJRBrtsDestination> getDestinations() {
        ArrayList<CJRBrtsDestination> arrayList = this.mDestinationList;
        return arrayList != null ? arrayList : this.mDestinations;
    }

    public String getRouteId() {
        return this.mRouteId;
    }

    public String getRouteName() {
        return this.mRouteName;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public void setSourceId(String str) {
        this.sourceId = str;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }

    public void setmRouteId(String str) {
        this.mRouteId = str;
    }
}
