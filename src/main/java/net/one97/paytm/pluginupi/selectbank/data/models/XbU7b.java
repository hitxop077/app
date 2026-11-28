package net.one97.paytm.pluginupi.selectbank.data.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class XbU7b {
    public static final BankIfscDetails eszJ2B0a(IfscResultV2 ifscResultV2) {
        Intrinsics.checkNotNullParameter(ifscResultV2, "<this>");
        String bankName = ifscResultV2.getBankName();
        if (bankName == null) {
            bankName = "Unknown Bank";
        }
        String str = bankName;
        String state = ifscResultV2.getState();
        if (state == null) {
            state = "Unknown State";
        }
        String str2 = state;
        String city = ifscResultV2.getCity();
        if (city == null) {
            city = "Unknown City";
        }
        String str3 = city;
        String branch = ifscResultV2.getBranch();
        if (branch == null) {
            branch = "Unknown Branch";
        }
        String str4 = branch;
        String branchAddress = ifscResultV2.getBranchAddress();
        if (branchAddress == null) {
            branchAddress = "Unknown Address";
        }
        String str5 = branchAddress;
        String ifscCode = ifscResultV2.getIfscCode();
        if (ifscCode == null) {
            ifscCode = "Unknown IFSC";
        }
        String str6 = ifscCode;
        Boolean impsSupported = ifscResultV2.getImpsSupported();
        return new BankIfscDetails(str, str2, str3, str4, str5, str6, Boolean.valueOf(impsSupported != null ? impsSupported.booleanValue() : false), null, 128, null);
    }
}
