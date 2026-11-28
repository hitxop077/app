package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\u0005H\u0016R \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/OnBoardingAid;", "", "<init>", "()V", "value", "", "name", "getName", "()Ljava/lang/String;", "link", "getLink", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingAid {
    public static final int $stable = 8;

    @SerializedName("name")
    private String name = "";

    @SerializedName("link")
    private String link = "";

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public String toString() {
        return " [ name = " + this.name + " , link = " + this.link + " ]";
    }
}
