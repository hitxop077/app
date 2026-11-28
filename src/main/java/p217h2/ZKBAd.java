package p217h2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b!\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"Lh2/ZKBAd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "joinedOn", "verifiedName", "businessName", "linkedBank", "crossBtn", "businessTag", "", "", "customTypes", "showInviteCtaIcon", "showDormantCtaIcon", "showInviteSubtitle", "showDormatSubtitle", "showReferralInviteSubtitle", "showReferralDormantSubtitle", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getJoinedOn", "()Ljava/lang/Boolean;", "getVerifiedName", "getBusinessName", "getLinkedBank", "getCrossBtn", "getBusinessTag", "Ljava/util/List;", "getCustomTypes", "()Ljava/util/List;", "getShowInviteCtaIcon", "getShowDormantCtaIcon", "getShowInviteSubtitle", "getShowDormatSubtitle", "getShowReferralInviteSubtitle", "getShowReferralDormantSubtitle", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("businessName")
    private final Boolean businessName;

    @SerializedName("businessTag")
    private final Boolean businessTag;

    @SerializedName("crossBtn")
    private final Boolean crossBtn;

    @SerializedName("customTypes")
    private final List<String> customTypes;

    @SerializedName("joinedOn")
    private final Boolean joinedOn;

    @SerializedName("linkedBank")
    private final Boolean linkedBank;

    @SerializedName("showDormantCtaIcon")
    private final Boolean showDormantCtaIcon;

    @SerializedName("showDormantSubtitle")
    private final Boolean showDormatSubtitle;

    @SerializedName("showInviteCtaIcon")
    private final Boolean showInviteCtaIcon;

    @SerializedName("showInviteSubtitle")
    private final Boolean showInviteSubtitle;

    @SerializedName("showDormantSubtitle2")
    private final Boolean showReferralDormantSubtitle;

    @SerializedName("showInviteSubtitle2")
    private final Boolean showReferralInviteSubtitle;

    @SerializedName("verifiedName")
    private final Boolean verifiedName;

    public ZKBAd(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, List<String> list, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12) {
        this.joinedOn = bool;
        this.verifiedName = bool2;
        this.businessName = bool3;
        this.linkedBank = bool4;
        this.crossBtn = bool5;
        this.businessTag = bool6;
        this.customTypes = list;
        this.showInviteCtaIcon = bool7;
        this.showDormantCtaIcon = bool8;
        this.showInviteSubtitle = bool9;
        this.showDormatSubtitle = bool10;
        this.showReferralInviteSubtitle = bool11;
        this.showReferralDormantSubtitle = bool12;
    }

    public final Boolean getBusinessName() {
        return this.businessName;
    }

    public final Boolean getBusinessTag() {
        return this.businessTag;
    }

    public final Boolean getCrossBtn() {
        return this.crossBtn;
    }

    public final List<String> getCustomTypes() {
        return this.customTypes;
    }

    public final Boolean getJoinedOn() {
        return this.joinedOn;
    }

    public final Boolean getLinkedBank() {
        return this.linkedBank;
    }

    public final Boolean getShowDormantCtaIcon() {
        return this.showDormantCtaIcon;
    }

    public final Boolean getShowDormatSubtitle() {
        return this.showDormatSubtitle;
    }

    public final Boolean getShowInviteCtaIcon() {
        return this.showInviteCtaIcon;
    }

    public final Boolean getShowInviteSubtitle() {
        return this.showInviteSubtitle;
    }

    public final Boolean getShowReferralDormantSubtitle() {
        return this.showReferralDormantSubtitle;
    }

    public final Boolean getShowReferralInviteSubtitle() {
        return this.showReferralInviteSubtitle;
    }

    public final Boolean getVerifiedName() {
        return this.verifiedName;
    }
}
