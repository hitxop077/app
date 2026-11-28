package com.paytmbank.networkmodule;

import android.content.Context;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy implements PBNetworkCommonApiListener {
    public final /* synthetic */ Map ca3iT;
    public final /* synthetic */ PBCommonNetworkCall.UserFacing dNE3s;
    public final /* synthetic */ String fdmP9GD;
    public final /* synthetic */ Context gmzPK;
    public final /* synthetic */ HashMap i2VlO;
    public final /* synthetic */ PBNetworkModuleErrorInterface njNibPNp;
    public final /* synthetic */ long pz7TsV;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ String vskcqLTQ;
    public final /* synthetic */ String xINpNt2d;
    public final /* synthetic */ int zYD7SXW6;
    public final /* synthetic */ ItX6BnZf zigsCJW;

    public VVpVRy(int i10, long j10, Context context, PBCommonNetworkCall.UserFacing userFacing, ItX6BnZf itX6BnZf, PBNetworkModuleErrorInterface pBNetworkModuleErrorInterface, String str, String str2, String str3, String str4, HashMap map, Map map2) {
        this.njNibPNp = pBNetworkModuleErrorInterface;
        this.vo5p9AUA = str;
        this.gmzPK = context;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = str2;
        this.fdmP9GD = str3;
        this.vskcqLTQ = str4;
        this.pz7TsV = j10;
        this.dNE3s = userFacing;
        this.i2VlO = map;
        this.zigsCJW = itX6BnZf;
        this.ca3iT = map2;
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        if (this.njNibPNp != null) {
            pBNetworkCustomError.getUrl();
            if (this.vo5p9AUA.equals(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString())) {
                return;
            }
            PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
            Context context = this.gmzPK;
            String str = this.xINpNt2d;
            String str2 = this.fdmP9GD;
            String str3 = this.vskcqLTQ;
            long j10 = this.pz7TsV;
            PBCommonNetworkCall.UserFacing userFacing = this.dNE3s;
            HashMap<String, String> map = this.i2VlO;
            String str4 = this.vo5p9AUA;
            ItX6BnZf itX6BnZf = this.zigsCJW;
            errorListner.onApiError(context, i10, str, str2, str3, j10, userFacing, map, str4, itX6BnZf == null ? null : itX6BnZf.aXYSYCVY(), "https://www.google.com|" + SFMiYa.eszJ2B0a + "|" + i10, this.ca3iT);
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (this.njNibPNp != null) {
            int i10 = pBNetworkDataModel.getNetworkResponse().statusCode;
            if (this.vo5p9AUA.equals(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString())) {
                return;
            }
            PBNetworkModuleErrorInterface errorListner = PBNetworkModule.getErrorListner();
            Context context = this.gmzPK;
            int i11 = this.zYD7SXW6;
            String str = this.xINpNt2d;
            String str2 = this.fdmP9GD;
            String str3 = this.vskcqLTQ;
            long j10 = this.pz7TsV;
            PBCommonNetworkCall.UserFacing userFacing = this.dNE3s;
            HashMap<String, String> map = this.i2VlO;
            String str4 = this.vo5p9AUA;
            ItX6BnZf itX6BnZf = this.zigsCJW;
            errorListner.onApiError(context, i11, str, str2, str3, j10, userFacing, map, str4, itX6BnZf == null ? null : itX6BnZf.aXYSYCVY(), "https://www.google.com|" + pBNetworkDataModel.getNetworkResponse().statusCode, this.ca3iT);
        }
    }
}
