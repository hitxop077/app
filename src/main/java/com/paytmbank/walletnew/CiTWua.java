package com.paytmbank.walletnew;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface CiTWua {
    void addAddAccountFragment(boolean z10);

    void addBeneficiaryListFragment();

    void addTransferSummaryFragment(boolean z10);

    void onSessionTimeOut();

    void saveAmountDetails(double d10, double d11, double d12, double d13, double d14);

    void saveBeneficiaryDetails(String str, String str2, String str3, boolean z10, String str4, String str5);

    void showInformatoryPopUp(double d10, List list);
}
