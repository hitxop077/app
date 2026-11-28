package net.one97.paytm.nativesdk.orflow.promo.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Request implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new Parcelable.Creator<Request>() { // from class: net.one97.paytm.nativesdk.orflow.promo.model.Request.1
        @Override // android.os.Parcelable.Creator
        public Request createFromParcel(Parcel parcel) {
            return new Request(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Request[] newArray(int i10) {
            return new Request[i10];
        }
    };
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private String requestBody;
    private int requestType;
    private String url;

    public Request(String str, Map<String, String> map) {
        this.url = str;
        this.queryParams = map;
        this.requestType = 0;
        this.requestBody = null;
        this.headers = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public Map<String, String> getParams() {
        return this.queryParams;
    }

    public String getRequestBody() {
        return this.requestBody;
    }

    public int getRequestType() {
        return this.requestType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public void setParams(Map<String, String> map) {
        this.queryParams = map;
    }

    public void setRequestBody(String str) {
        this.requestBody = str;
    }

    public void setRequestType(int i10) {
        this.requestType = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.url);
        parcel.writeInt(this.headers.size());
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        parcel.writeInt(this.queryParams.size());
        for (Map.Entry<String, String> entry2 : this.queryParams.entrySet()) {
            parcel.writeString(entry2.getKey());
            parcel.writeString(entry2.getValue());
        }
        parcel.writeString(this.requestBody);
        parcel.writeInt(this.requestType);
    }

    public Request(int i10, String str, Map<String, String> map, Map<String, String> map2, String str2) {
        this.headers = map;
        this.queryParams = map2;
        this.requestBody = str2;
        this.requestType = i10;
        this.url = str;
    }

    public Request(Parcel parcel) {
        this.url = parcel.readString();
        int i10 = parcel.readInt();
        this.headers = new HashMap(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.headers.put(parcel.readString(), parcel.readString());
        }
        int i12 = parcel.readInt();
        this.queryParams = new HashMap(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            this.queryParams.put(parcel.readString(), parcel.readString());
        }
        this.requestBody = parcel.readString();
        this.requestType = parcel.readInt();
    }
}
