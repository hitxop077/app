package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRLocaleData extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("ERROR")
    public String ERROR;

    @SerializedName("MESSAGE")
    public String MESSAGE;

    @SerializedName("STATUS")
    public String STATUS;

    @SerializedName("bn-IN")
    private ArrayList<LangEntity> banglaData;

    @SerializedName(SDKConstants.GA_LABEL_ENG_LANG)
    private ArrayList<LangEntity> englishData;

    @SerializedName("gu-IN")
    private ArrayList<LangEntity> gujaratiData;

    @SerializedName("hasnext")
    public boolean hasNext;

    @SerializedName("hi_Latn-IN")
    private ArrayList<LangEntity> higlishData;

    @SerializedName("hi-IN")
    private ArrayList<LangEntity> hindiData;

    @SerializedName("kn-IN")
    private ArrayList<LangEntity> kannadaData;

    @SerializedName("ml-IN")
    private ArrayList<LangEntity> malayalamData;

    @SerializedName("mr-IN")
    private ArrayList<LangEntity> marathiData;

    @SerializedName("or-IN")
    private ArrayList<LangEntity> odiaData;

    @SerializedName("pa-IN")
    private ArrayList<LangEntity> punjabiData;

    @SerializedName("ta-IN")
    private ArrayList<LangEntity> tamilData;

    @SerializedName("te-IN")
    private ArrayList<LangEntity> teluguData;

    public ArrayList<LangEntity> getData() {
        ArrayList<LangEntity> arrayList = this.hindiData;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<LangEntity> arrayList2 = this.englishData;
        if (arrayList2 != null) {
            return arrayList2;
        }
        ArrayList<LangEntity> arrayList3 = this.gujaratiData;
        if (arrayList3 != null) {
            return arrayList3;
        }
        ArrayList<LangEntity> arrayList4 = this.marathiData;
        if (arrayList4 != null) {
            return arrayList4;
        }
        ArrayList<LangEntity> arrayList5 = this.teluguData;
        if (arrayList5 != null) {
            return arrayList5;
        }
        ArrayList<LangEntity> arrayList6 = this.banglaData;
        if (arrayList6 != null) {
            return arrayList6;
        }
        ArrayList<LangEntity> arrayList7 = this.tamilData;
        if (arrayList7 != null) {
            return arrayList7;
        }
        ArrayList<LangEntity> arrayList8 = this.kannadaData;
        if (arrayList8 != null) {
            return arrayList8;
        }
        ArrayList<LangEntity> arrayList9 = this.malayalamData;
        if (arrayList9 != null) {
            return arrayList9;
        }
        ArrayList<LangEntity> arrayList10 = this.punjabiData;
        if (arrayList10 != null) {
            return arrayList10;
        }
        ArrayList<LangEntity> arrayList11 = this.odiaData;
        if (arrayList11 != null) {
            return arrayList11;
        }
        ArrayList<LangEntity> arrayList12 = this.higlishData;
        if (arrayList12 != null) {
            return arrayList12;
        }
        return null;
    }
}
