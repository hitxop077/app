package easypay.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PreferenceList implements Serializable {

    @SerializedName("prefList")
    private List<AssistDetailsResponse> prefList = new ArrayList();

    public List<AssistDetailsResponse> getPrefList() {
        return this.prefList;
    }

    public void setPrefList(List<AssistDetailsResponse> list) {
        this.prefList = list;
    }
}
