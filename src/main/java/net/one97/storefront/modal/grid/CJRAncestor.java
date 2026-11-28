package net.one97.storefront.modal.grid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRAncestor implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("id")
    private String mAncestorID;

    @SerializedName("name")
    private String mAncestorName;

    @SerializedName(Item.KEY_URL_KEY)
    private String mURLKey;

    public String getmAncestorID() {
        return this.mAncestorID;
    }

    public String getmAncestorName() {
        return this.mAncestorName;
    }

    public String getmURLKey() {
        return this.mURLKey;
    }

    public void setmAncestorID(String str) {
        this.mAncestorID = str;
    }

    public void setmAncestorName(String str) {
        this.mAncestorName = str;
    }

    public void setmURLKey(String str) {
        this.mURLKey = str;
    }
}
