package net.one97.paytm.pluginupi.accountlinking.common.data.model;

import Mj.UpiProfileDetail;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends H8UuVVi {

    @SerializedName("respDetails")
    private MY3jR accountDetails;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.common.data.model.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1859AAnYcst extends SFMiYa {

        @SerializedName(HicDZW.KEY_ACC_REF_ID)
        private String accRefId;

        public C1859AAnYcst() {
        }

        public String getAccRefId() {
            return this.accRefId;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends SFMiYa {

        @SerializedName("newAccountsAdded")
        private ArrayList<C1859AAnYcst> newAccountsAdded;

        @SerializedName("profileDetail")
        private UpiProfileDetail profileDetail;

        public MY3jR() {
        }

        public ArrayList<C1859AAnYcst> getNewAccountsAdded() {
            return this.newAccountsAdded;
        }

        public UpiProfileDetail getProfileDetail() {
            return this.profileDetail;
        }
    }

    public MY3jR getAccountDetails() {
        return this.accountDetails;
    }
}
