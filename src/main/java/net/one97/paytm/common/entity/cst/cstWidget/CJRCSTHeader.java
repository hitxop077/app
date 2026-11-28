package net.one97.paytm.common.entity.cst.cstWidget;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTHeader implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3894id;

    @SerializedName("serialVersionUID")
    private final Long serialVersionUID = 1L;

    @SerializedName(SFMiYa.CST_WIDGET)
    private ArrayList<CJRCSTWidget> widget = null;

    public String getId() {
        return this.f3894id;
    }

    public Long getSerialVersionUID() {
        return this.serialVersionUID;
    }

    public ArrayList<CJRCSTWidget> getWidget() {
        return this.widget;
    }

    public void setId(String str) {
        this.f3894id = str;
    }

    public void setWidget(ArrayList<CJRCSTWidget> arrayList) {
        this.widget = arrayList;
    }
}
