package net.one97.paytm.common.entity.events;

import Ac.RFQ3AA8;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class EventsTravellerResponseModel extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("flag")
    private int flag = 0;

    @SerializedName("form")
    private ArrayList<ArrayList<EventsInputForm>> form;

    @SerializedName("providerOid")
    private String providerOid;

    private void populateValuesToForm(Object obj, EventsInputForm eventsInputForm) throws JSONException {
        if (obj == null || eventsInputForm == null) {
            return;
        }
        String type = eventsInputForm.getType();
        if (TextUtils.isEmpty(type)) {
            return;
        }
        int i10 = 0;
        if (type.equalsIgnoreCase("checkbox")) {
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayList = new ArrayList();
            while (i10 < jSONArray.length()) {
                FormValuesData formValuesData = new FormValuesData();
                formValuesData.setValue(jSONArray.getJSONObject(i10).getString("value"));
                arrayList.add(formValuesData);
                i10++;
            }
            eventsInputForm.setCheckBoxListValues(arrayList);
            return;
        }
        if (type.equalsIgnoreCase("dropdown")) {
            JSONArray jSONArray2 = (JSONArray) obj;
            ArrayList arrayList2 = new ArrayList();
            while (i10 < jSONArray2.length()) {
                arrayList2.add(jSONArray2.getString(i10));
                i10++;
            }
            eventsInputForm.setDropDownListValues(arrayList2);
            return;
        }
        if (type.equalsIgnoreCase("radio")) {
            JSONArray jSONArray3 = (JSONArray) obj;
            ArrayList arrayList3 = new ArrayList();
            while (i10 < jSONArray3.length()) {
                arrayList3.add(jSONArray3.getString(i10));
                i10++;
            }
            eventsInputForm.setRadioListValues(arrayList3);
        }
    }

    public int getFlag() {
        return this.flag;
    }

    public ArrayList<ArrayList<EventsInputForm>> getForm() {
        return this.form;
    }

    public String getProviderOid() {
        return this.providerOid;
    }

    public void parseJsonString(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("flag")) {
                this.flag = jSONObject.getInt("flag");
            }
            int i10 = this.flag;
            if (i10 == 0) {
                this.form = null;
                return;
            }
            if (i10 == 1) {
                this.providerOid = jSONObject.getString("providerOid");
                JSONArray jSONArray = jSONObject.getJSONArray("form");
                this.form = new ArrayList<>();
                int i11 = 0;
                while (i11 < jSONArray.length()) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                    ArrayList<EventsInputForm> arrayList = new ArrayList<>();
                    int i12 = 0;
                    while (i12 < jSONArray2.length()) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i12);
                        JSONArray jSONArray3 = jSONArray;
                        EventsInputForm eventsInputForm = new EventsInputForm();
                        if (jSONObject2.has("title")) {
                            eventsInputForm.setTitle(jSONObject2.getString("title"));
                        }
                        if (jSONObject2.has("type")) {
                            eventsInputForm.setType(jSONObject2.getString("type"));
                        }
                        if (jSONObject2.has(RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED)) {
                            eventsInputForm.setApplied(jSONObject2.getString(RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED));
                        }
                        if (jSONObject2.has("id")) {
                            eventsInputForm.setId(jSONObject2.getString("id"));
                        }
                        if (jSONObject2.has("regex")) {
                            eventsInputForm.setRegex(jSONObject2.getString("regex"));
                        }
                        if (jSONObject2.has("values")) {
                            populateValuesToForm(jSONObject2.get("values"), eventsInputForm);
                        }
                        if (jSONObject2.has("seat_id")) {
                            eventsInputForm.setSeatId(jSONObject2.getString("seat_id"));
                        }
                        if (jSONObject2.has("provider_seat_id")) {
                            eventsInputForm.setProviderSeatId(jSONObject2.getString("provider_seat_id"));
                        }
                        if (jSONObject2.has("info_type")) {
                            eventsInputForm.setInfoType(jSONObject2.getString("info_type"));
                        }
                        arrayList.add(eventsInputForm);
                        i12++;
                        jSONArray = jSONArray3;
                        i11 = i11;
                    }
                    JSONArray jSONArray4 = jSONArray;
                    int i13 = i11;
                    this.form.add(arrayList);
                    i11 = i13 + 1;
                    jSONArray = jSONArray4;
                }
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        EventsTravellerResponseModel eventsTravellerResponseModel = new EventsTravellerResponseModel();
        eventsTravellerResponseModel.parseJsonString(str);
        return eventsTravellerResponseModel;
    }

    public void setFlag(int i10) {
        this.flag = i10;
    }

    public void setForm(ArrayList<ArrayList<EventsInputForm>> arrayList) {
        this.form = arrayList;
    }

    public void setProviderOid(String str) {
        this.providerOid = str;
    }
}
