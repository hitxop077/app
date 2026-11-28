package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR*\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/referral/model/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "version", "I", "getVersion", "()I", "frequency", "getFrequency", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "keywords", "Ljava/util/ArrayList;", "getKeywords", "()Ljava/util/ArrayList;", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("frequency")
    private final int frequency;

    @SerializedName("keywords")
    private final ArrayList<String> keywords = new ArrayList<>();

    @SerializedName("version")
    private final int version;

    public final int getFrequency() {
        return this.frequency;
    }

    public final ArrayList<String> getKeywords() {
        return this.keywords;
    }

    public final int getVersion() {
        return this.version;
    }
}
