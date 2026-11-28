package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ViewDataSource implements Serializable {

    @SerializedName(p497q7.SFMiYa.CONTAINER_ID)
    private String containerId;

    @SerializedName("container_instance_id")
    private String containerInstanceId;

    @SerializedName("list_id")
    private String listId;

    @SerializedName("type")
    private String type;

    public String getContainerId() {
        return this.containerId;
    }

    public String getContainerInstanceId() {
        return this.containerInstanceId;
    }

    public String getListId() {
        return this.listId;
    }

    public String getType() {
        return this.type;
    }

    public void setContainerId(String str) {
        this.containerId = str;
    }

    public void setContainerInstanceId(String str) {
        this.containerInstanceId = str;
    }

    public void setListId(String str) {
        this.listId = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
