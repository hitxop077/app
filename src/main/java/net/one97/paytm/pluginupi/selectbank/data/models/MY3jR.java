package net.one97.paytm.pluginupi.selectbank.data.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "()V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", SFMiYa.KEY_DETAILS, "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "AAnYcst", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(SFMiYa.KEY_DETAILS)
    public AAnYcst details;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR;)V", "", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "providers", "Ljava/util/List;", "topProviders", "", "supportedPSPs", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AAnYcst extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("providers")
        public List<C1889MY3jR> providers;

        @SerializedName("SupportedPsps")
        public List<String> supportedPSPs;

        @SerializedName("topProviders")
        public List<C1889MY3jR> topProviders;

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.data.models.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\b\"\u0004\b*\u0010\nR\u0016\u0010+\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010'¨\u0006,"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "()V", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "", "_id", "Ljava/lang/Integer;", "get_id", "()Ljava/lang/Integer;", "set_id", "(Ljava/lang/Integer;)V", "regMobFormat", "getRegMobFormat", "setRegMobFormat", "iin", "getIin", "setIin", "accountProvider", "ifsc", "bankLogoUrl", "defaultIfsc", "getDefaultIfsc", "setDefaultIfsc", "", "searchKeywords", "Ljava/util/List;", "getSearchKeywords", "()Ljava/util/List;", "setSearchKeywords", "(Ljava/util/List;)V", "", "isTopBank", "Z", "pspMandated", "getPspMandated", "setPspMandated", "isFromSMSIfscMatched", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C1889MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {
        public static final int $stable = 8;

        @SerializedName("_id")
        private Integer _id;

        @SerializedName("account-provider")
        public String accountProvider;

        @SerializedName("logo-url")
        public String bankLogoUrl;

        @SerializedName("defaultIfsc")
        private String defaultIfsc;
        private String id;

        @SerializedName("ifsc")
        public String ifsc;

        @SerializedName("iin")
        private String iin = "";
        public boolean isFromSMSIfscMatched;

        @SerializedName("isTopBank")
        public boolean isTopBank;

        @SerializedName("pspMandated")
        private String pspMandated;

        @SerializedName("reg-mob-format")
        private String regMobFormat;

        @SerializedName("search_keywords")
        private List<String> searchKeywords;

        public final String getDefaultIfsc() {
            return this.defaultIfsc;
        }

        public final String getId() {
            return this.id;
        }

        public final String getIin() {
            return this.iin;
        }

        public final String getPspMandated() {
            return this.pspMandated;
        }

        public final String getRegMobFormat() {
            return this.regMobFormat;
        }

        public final List<String> getSearchKeywords() {
            return this.searchKeywords;
        }

        public final Integer get_id() {
            return this._id;
        }

        public final void setDefaultIfsc(String str) {
            this.defaultIfsc = str;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setIin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.iin = str;
        }

        public final void setPspMandated(String str) {
            this.pspMandated = str;
        }

        public final void setRegMobFormat(String str) {
            this.regMobFormat = str;
        }

        public final void setSearchKeywords(List<String> list) {
            this.searchKeywords = list;
        }

        public final void set_id(Integer num) {
            this._id = num;
        }
    }
}
