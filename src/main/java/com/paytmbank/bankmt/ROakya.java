package com.paytmbank.bankmt;

import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ROakya {
    public static final ROakya eszJ2B0a = new ROakya();

    public final y eszJ2B0a(ContactDetail contactsResponse) {
        Intrinsics.checkNotNullParameter(contactsResponse, "contactsResponse");
        String imageUrl = contactsResponse.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        String str = imageUrl;
        y yVar = new y();
        yVar.yxejkub(contactsResponse.getCmId());
        String lastTxnAmount = contactsResponse.getLastTxnAmount();
        S s10 = new S(null, lastTxnAmount != null ? Double.valueOf(Double.parseDouble(lastTxnAmount)) : null, contactsResponse.getLastTxnAmount(), null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, 2097145, null);
        X x10 = new X(contactsResponse.getContactName(), null, str, contactsResponse.getDisplayProfileHex(), contactsResponse.getBankingName(), null, KPH7ZX6.eszJ2B0a.rtsRj(contactsResponse.getContactName()), contactsResponse.getPrimaryPhoneNumber(), contactsResponse.getPrimaryPhoneNumber(), null, null, null, null, null, null, null, null, null, null, 523810, null);
        g1 g1Var = new g1(null, null, null, null, null, "WALLET-WALLET", null, null, null, false, "Paytm Payments Bank Wallet", null, null, null, null, null, null, null, "WALLET", null, "ENABLED", null, null, null, null, null, null, null, null, false, null, null, null, null, -1311777, 3, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(g1Var);
        yVar.zDWsfFRp(new L(null, null, null, null, null, arrayList, g1Var, 0, null, null, null, null, null, null, 16287, null));
        yVar.osx7Pl0E(x10);
        yVar.ivfTYNl(s10);
        return yVar;
    }
}
