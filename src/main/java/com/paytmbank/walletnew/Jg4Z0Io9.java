package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Jg4Z0Io9 extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("data")
    private ArrayList<BeneficiaryEntity> f2538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("totalCount")
    private int f2539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private MY3jR f2540c;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {

        @SerializedName("errorMsg")
        private String aXYSYCVY;

        @SerializedName("errorCode")
        private String eszJ2B0a;

        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public ArrayList a() {
        return this.f2538a;
    }

    public MY3jR b() {
        return this.f2540c;
    }

    public int c() {
        return this.f2539b;
    }
}
