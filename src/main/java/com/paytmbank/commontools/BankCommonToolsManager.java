package com.paytmbank.commontools;

import Y7.RNKsLmd;
import Y7.VX4rr;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/paytmbank/commontools/BankCommonToolsManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "init", "", "dataProvider", "Lcom/paytmbank/commontools/appmanager/BankAppManagerDataProvider;", "checkAndMigrateSharedPrefData", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankCommonToolsManager {
    public static final BankCommonToolsManager INSTANCE = new BankCommonToolsManager();
    private static final String TAG = "BankCommonToolsManager";

    private BankCommonToolsManager() {
    }

    public final void checkAndMigrateSharedPrefData() {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new VX4rr(null), 3, null);
    }

    public final void init(BankAppManagerDataProvider dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProviderImpl");
        PBLogs.INSTANCE.d("AppManagerModule", "initAppManagerModule");
        RNKsLmd rNKsLmd = new RNKsLmd();
        rNKsLmd.eszJ2B0a = dataProvider;
        RNKsLmd.aXYSYCVY = rNKsLmd;
    }
}
