package com.paytmbank.walletnew;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DuA2vx extends IDClkQ0 {
    public final Activity aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final int ivfTYNl;
    public final CJRSubWallet osx7Pl0E;
    public final ArrayList zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            IMjdbpj iMjdbpj = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((XaeRKn) iMjdbpj).B();
            IMjdbpj iMjdbpj2 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((XaeRKn) iMjdbpj2).u();
            IMjdbpj iMjdbpj3 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((XaeRKn) iMjdbpj3).m();
            IMjdbpj iMjdbpj4 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj4);
            ((XaeRKn) iMjdbpj4).cS1hSU(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            IMjdbpj iMjdbpj = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((XaeRKn) iMjdbpj).gzG2nSGx((PBPGTokenList) pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            IMjdbpj iMjdbpj = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((XaeRKn) iMjdbpj).B();
            IMjdbpj iMjdbpj2 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((XaeRKn) iMjdbpj2).u();
            IMjdbpj iMjdbpj3 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((XaeRKn) iMjdbpj3).m();
            IMjdbpj iMjdbpj4 = DuA2vx.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj4);
            ((XaeRKn) iMjdbpj4).cS1hSU(pBNetworkCustomError);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuA2vx(XaeRKn xaeRKn, Activity activity, int i10, CJRSubWallet cJRSubWallet) {
        super(xaeRKn);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.zDWsfFRp = new ArrayList();
        this.aXYSYCVY = activity;
        this.ivfTYNl = i10;
        this.osx7Pl0E = cJRSubWallet;
    }

    public static final void zDWsfFRp(DuA2vx duA2vx, PBNetworkDataModel pBNetworkDataModel) {
        IMjdbpj iMjdbpj = duA2vx.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((XaeRKn) iMjdbpj).vskcqLTQ(pBNetworkDataModel);
    }

    public final int dUI84() {
        return this.dUI84;
    }

    public final void eLbhX59K(int i10) {
        this.dUI84 = i10;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public void ivfTYNl(String str, JSONObject jSONObject, String str2) {
        String strIvfTYNl = p497q7.Lx1jI.ivfTYNl(this.aXYSYCVY, str);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", str2);
        map.put("Accept-Encoding", "gzip");
        String string = jSONObject != null ? jSONObject.toString() : null;
        p497q7.Lx1jI.cSLNcU("PVN", "----> URL ::" + strIvfTYNl);
        p497q7.Lx1jI.cSLNcU("PVN", "----> JSON ::" + string);
        if (URLUtil.isValidUrl(strIvfTYNl)) {
            if (p497q7.Lx1jI.eGN7m5(this.aXYSYCVY)) {
                IMjdbpj iMjdbpj = this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((XaeRKn) iMjdbpj).s();
                HTkVBZ3.eszJ2B0a(this.aXYSYCVY).aXYSYCVY(new MwFCYRl(strIvfTYNl, new HQRREN() { // from class: com.paytmbank.walletnew.MHwrO
                    @Override // com.paytmbank.walletnew.HQRREN
                    public final void onResponse(Object obj) {
                        DuA2vx.zDWsfFRp(this.njNibPNp, (PBNetworkDataModel) obj);
                    }
                }, new MY3jR(), new ANa7XE(), null, map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, DuA2vx.class.getName()));
                return;
            }
            IMjdbpj iMjdbpj2 = this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((XaeRKn) iMjdbpj2).B();
            IMjdbpj iMjdbpj3 = this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((XaeRKn) iMjdbpj3).pl7gz(strIvfTYNl, jSONObject, str2);
        }
    }

    public void oZ7qYn() {
        IMjdbpj iMjdbpj = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((XaeRKn) iMjdbpj).d();
        if (!TextUtils.isEmpty(AZpXlk8.eszJ2B0a.zDWsfFRp(this.aXYSYCVY.getApplicationContext(), "sso_token=", "", true))) {
            PassbookHelper.getImplListener().getWalletTokenFromJarvis(this.aXYSYCVY, new AAnYcst(), PBCommonNetworkCall.VerticalId.PB_WALLET);
            return;
        }
        IMjdbpj iMjdbpj2 = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj2);
        ((XaeRKn) iMjdbpj2).m();
        IMjdbpj iMjdbpj3 = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj3);
        ((XaeRKn) iMjdbpj3).o();
    }

    public LinkedHashMap osx7Pl0E() {
        return null;
    }

    public void rjljd6i() {
    }

    public void zPJpxWz() {
    }
}
