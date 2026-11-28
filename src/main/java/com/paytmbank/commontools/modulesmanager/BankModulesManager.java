package com.paytmbank.commontools.modulesmanager;

import Y7.JQAVH;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.commontools.modulesmanager.ui.BankModulesManagerActivity;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/commontools/modulesmanager/BankModulesManager;", "", "<init>", "()V", "initBankModules", "", "response", "Lcom/paytmbank/commontools/utils/BankModulesInitChecksResponse;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "showLoader", "", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankModulesManager {
    public static final BankModulesManager INSTANCE = new BankModulesManager();

    private BankModulesManager() {
    }

    public static /* synthetic */ void initBankModules$default(BankModulesManager bankModulesManager, BankModulesInitChecksResponse bankModulesInitChecksResponse, AppCompatActivity appCompatActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            appCompatActivity = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        bankModulesManager.initBankModules(bankModulesInitChecksResponse, appCompatActivity, z10);
    }

    public final void initBankModules(BankModulesInitChecksResponse response, AppCompatActivity activity, boolean showLoader) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!showLoader || activity == null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new JQAVH(response, null), 3, null);
            return;
        }
        PBLogs pBLogs = PBLogs.INSTANCE;
        pBLogs.d("BankModulesManager", "initBankModules");
        BankModulesInitChecksResponse bankModulesInitChecksResponse = BankModulesManagerActivity.gmzPK;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(activity, "activity");
        pBLogs.d("BankModulesManager", "startLoader");
        if (BankModulesManagerActivity.gmzPK == null) {
            pBLogs.d("BankModulesManager", "startLoader:: starting loader");
            BankModulesManagerActivity.gmzPK = response;
            activity.startActivity(new Intent(activity, (Class<?>) BankModulesManagerActivity.class));
        }
    }
}
