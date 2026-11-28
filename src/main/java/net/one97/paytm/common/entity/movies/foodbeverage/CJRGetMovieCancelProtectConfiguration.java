package net.one97.paytm.common.entity.movies.foodbeverage;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGetMovieCancelProtectConfiguration implements IJRDataModel {

    @SerializedName("age")
    private Integer age;

    @SerializedName("client_id")
    private Integer client_id;

    @SerializedName("conv_fee")
    private Double conv_fee;

    @SerializedName("email_id")
    private String email_id;

    @SerializedName("end_date_time")
    private String end_date_time;

    @SerializedName("gender")
    private String gender;

    @SerializedName("insurance_id")
    private Integer insurance_id;

    @SerializedName("insured_item_price")
    private Double insured_item_price;

    @SerializedName(SFMiYa.KEY_MAX_CLAIM_AMOUNT)
    private Double max_claim_amount;

    @SerializedName("name")
    private String name;

    @SerializedName("premium")
    private String premium;

    @SerializedName("price")
    private Double price;

    @SerializedName("start_date_time")
    private String start_date_time;

    @SerializedName("type")
    private String type;

    public Integer getAge() {
        return this.age;
    }

    public Integer getClient_id() {
        return this.client_id;
    }

    public Double getConv_fee() {
        return this.conv_fee;
    }

    public String getEmail_id() {
        return this.email_id;
    }

    public String getEnd_date_time() {
        return this.end_date_time;
    }

    public String getGender() {
        return this.gender;
    }

    public Integer getInsurance_id() {
        return this.insurance_id;
    }

    public Double getInsured_item_price() {
        return this.insured_item_price;
    }

    public Double getMax_claim_amount() {
        return this.max_claim_amount;
    }

    public String getName() {
        return this.name;
    }

    public String getPremium() {
        return this.premium;
    }

    public Double getPrice() {
        return this.price;
    }

    public String getStart_date_time() {
        return this.start_date_time;
    }

    public String getType() {
        return this.type;
    }

    public void setAge(Integer num) {
        this.age = num;
    }

    public void setClient_id(Integer num) {
        this.client_id = num;
    }

    public void setConv_fee(Double d10) {
        this.conv_fee = d10;
    }

    public void setEmail_id(String str) {
        this.email_id = str;
    }

    public void setEnd_date_time(String str) {
        this.end_date_time = str;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setInsurance_id(Integer num) {
        this.insurance_id = num;
    }

    public void setInsured_item_price(Double d10) {
        this.insured_item_price = d10;
    }

    public void setMax_claim_amount(Double d10) {
        this.max_claim_amount = d10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPremium(String str) {
        this.premium = str;
    }

    public void setPrice(Double d10) {
        this.price = d10;
    }

    public void setStart_date_time(String str) {
        this.start_date_time = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
