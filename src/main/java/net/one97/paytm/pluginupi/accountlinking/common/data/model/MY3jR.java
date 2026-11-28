package net.one97.paytm.pluginupi.accountlinking.common.data.model;

import Mj.UpiMultiPspBankAccount;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends H8UuVVi {

    @SerializedName("respDetails")
    private C1860MY3jR accountDetails;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.common.data.model.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1860MY3jR extends SFMiYa {

        @SerializedName("isAccountAlreadyLinked")
        private boolean accountAlreadyLinked;

        @SerializedName("accounts")
        private ArrayList<UpiMultiPspBankAccount> accounts;

        @SerializedName("autoBankLinkingIfsc")
        private String autoBankLinkingIfsc;

        @SerializedName("autoBankLinkingOnFailure")
        private boolean autoBankLinkingOnFailure;

        public C1860MY3jR() {
        }

        public ArrayList<UpiMultiPspBankAccount> getAccounts() {
            return this.accounts;
        }

        public String getAutoBankLinkingIfsc() {
            return this.autoBankLinkingIfsc;
        }

        public boolean isAccountAlreadyLinked() {
            return this.accountAlreadyLinked;
        }

        public boolean isAutoBankLinkingOnFailure() {
            return this.autoBankLinkingOnFailure;
        }
    }

    public C1860MY3jR getAccountDetails() {
        return this.accountDetails;
    }
}
