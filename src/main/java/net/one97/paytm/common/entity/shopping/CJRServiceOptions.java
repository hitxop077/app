package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRServiceOptions implements IJRDataModel {

    @SerializedName("actions")
    private ArrayList<CJRServiceActions> mActions;

    public ArrayList<CJRServiceActions> getActions() {
        return this.mActions;
    }
}
