package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTHomeIssues implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3913id;

    @SerializedName("isLoggedIn")
    private boolean isLoggedIn;

    @SerializedName("reasonsList")
    private ArrayList<CJRReplacementReason> reasonsList;

    public String getId() {
        return this.f3913id;
    }

    public ArrayList<CJRReplacementReason> getReasonsList() {
        return this.reasonsList;
    }

    public boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    public void setId(String str) {
        this.f3913id = str;
    }

    public void setLoggedIn(boolean z10) {
        this.isLoggedIn = z10;
    }

    public void setReasonsList(ArrayList<CJRReplacementReason> arrayList) {
        this.reasonsList = arrayList;
    }
}
