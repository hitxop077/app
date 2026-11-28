package com.paytmbank.walletnew;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LzHtV implements Htm2j0A, MVzvE {
    public final String gmzPK;
    public final Context njNibPNp;
    public final String vo5p9AUA;
    public MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();

        void b();

        void onSuccess(PBNetworkDataModel pBNetworkDataModel);
    }

    public LzHtV(Context mContext, String mSMSMessage, String mMobileNo) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSMSMessage, "mSMSMessage");
        Intrinsics.checkNotNullParameter(mMobileNo, "mMobileNo");
        this.njNibPNp = mContext;
        this.vo5p9AUA = mSMSMessage;
        this.gmzPK = mMobileNo;
    }

    public static final void eLbhX59K(LzHtV lzHtV, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        MY3jR mY3jR = lzHtV.zYD7SXW6;
        if (mY3jR != null) {
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.b();
        }
    }

    public static final void zDWsfFRp(LzHtV lzHtV, BfwhFBL bfwhFBL, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (p497q7.Lx1jI.eGN7m5(lzHtV.njNibPNp)) {
            bfwhFBL.ivfTYNl();
        } else {
            lzHtV.ivfTYNl(bfwhFBL);
        }
    }

    @Override // com.paytmbank.walletnew.Htm2j0A
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        MY3jR mY3jR;
        if (pBNetworkDataModel instanceof EfnyevO) {
            MY3jR mY3jR2 = this.zYD7SXW6;
            if (mY3jR2 == null) {
                return;
            }
            Intrinsics.checkNotNull(mY3jR2);
            mY3jR2.onSuccess(pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof Tubaa1) {
            MY3jR mY3jR3 = this.zYD7SXW6;
            if (mY3jR3 == null) {
                return;
            }
            Intrinsics.checkNotNull(mY3jR3);
            mY3jR3.onSuccess(pBNetworkDataModel);
            return;
        }
        if (!(pBNetworkDataModel instanceof OnA77TW) || (mY3jR = this.zYD7SXW6) == null) {
            return;
        }
        Intrinsics.checkNotNull(mY3jR);
        mY3jR.onSuccess(pBNetworkDataModel);
    }

    public final BfwhFBL eszJ2B0a(String str) {
        String strZDWsfFRp = p497q7.Lx1jI.zDWsfFRp(this.njNibPNp, PaymentsLimitHelper.getProvider().getResendOTPURL());
        HashMap map = new HashMap();
        map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.njNibPNp));
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("state", str);
            jSONObject.put("request", jSONObject2);
        } catch (JSONException e10) {
            e10.toString();
        }
        return new BfwhFBL(strZDWsfFRp, this, this, new OnA77TW(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, "Otprequesthandler.java");
    }

    public final void ivfTYNl(final BfwhFBL request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AlertDialog.Builder builder = new AlertDialog.Builder(this.njNibPNp);
        builder.setTitle(this.njNibPNp.getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(this.njNibPNp.getResources().getString(KOcix7AQ.no_internet));
        builder.setCancelable(false);
        builder.setPositiveButton(this.njNibPNp.getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.MCUSO
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LzHtV.zDWsfFRp(this.njNibPNp, request, dialogInterface, i10);
            }
        });
        builder.setNegativeButton(this.njNibPNp.getResources().getString(KOcix7AQ.network_retry_no), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.HUwff
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LzHtV.eLbhX59K(this.njNibPNp, dialogInterface, i10);
            }
        });
        builder.show();
    }

    @Override // com.paytmbank.walletnew.MVzvE
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.a();
        }
    }

    public final void osx7Pl0E(String otpState, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(otpState, "otpState");
        this.zYD7SXW6 = mY3jR;
        BfwhFBL bfwhFBLEszJ2B0a = eszJ2B0a(otpState);
        if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
            bfwhFBLEszJ2B0a.ivfTYNl();
        } else {
            ivfTYNl(bfwhFBLEszJ2B0a);
        }
    }
}
