package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.coreModel.PBDataModelItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/paytmbank/walletnew/ANdw3bYe;", "Lcom/paytmbank/walletnew/coreModel/PBDataModelItem;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRDataModelItem;", "<init>", "()V", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Ljava/lang/String;", "b", "getName", "", "J", "serialVersionUID", "Ljava/lang/String;", "mStatusCode", "c", "mStatusMessage", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ANdw3bYe extends PBDataModelItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final long serialVersionUID = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusCode")
    private final String mStatusCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusMessage")
    private final String mStatusMessage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMStatusCode() {
        return this.mStatusCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMStatusMessage() {
        return this.mStatusMessage;
    }

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        return null;
    }
}
