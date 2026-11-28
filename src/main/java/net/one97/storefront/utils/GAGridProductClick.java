package net.one97.storefront.utils;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.ga.GaEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GAGridProductClick implements GaEvent {

    @SerializedName(SFConstants.CLICK)
    private ClickData data;

    /* JADX INFO: compiled from: Obfuscated */
    public static class ActionField {

        @SerializedName("list")
        private String listType;

        public String getListType() {
            return this.listType;
        }

        public void setListType(String str) {
            this.listType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ClickData {

        @SerializedName("actionField")
        private ActionField field;

        @SerializedName(p497q7.SFMiYa.UTILITY_KEY_PRODUCTS)
        private List<GAImpression> gaImpressions = new ArrayList();

        public ActionField getField() {
            return this.field;
        }

        public List<GAImpression> getGaImpressions() {
            return this.gaImpressions;
        }

        public void setField(ActionField actionField) {
            this.field = actionField;
        }

        public void setGaImpressions(List<GAImpression> list) {
            this.gaImpressions = list;
        }
    }

    public ClickData getData() {
        return this.data;
    }

    public void setData(ClickData clickData) {
        this.data = clickData;
    }

    @Override // net.one97.storefront.ga.GaEvent
    public String toJson() {
        return new Gson().toJson(this, GAGridProductClick.class);
    }
}
