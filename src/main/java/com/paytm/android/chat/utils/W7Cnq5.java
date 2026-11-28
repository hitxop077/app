package com.paytm.android.chat.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class W7Cnq5 {
    public static final boolean aXYSYCVY(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return Intrinsics.areEqual(category, "wallet_add_money") || Intrinsics.areEqual(category, "wallet_p2m") || Intrinsics.areEqual(category, "wallet_p2p_receiver") || Intrinsics.areEqual(category, "wallet_p2p_sender");
    }

    public static final boolean eszJ2B0a(List list) {
        String strAXYSYCVY;
        try {
            List list2 = list;
            if (list2 == null || list2.isEmpty() || (strAXYSYCVY = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(N2.MY3jR.eszJ2B0a().mK94T().getUserId()))) == null) {
                return false;
            }
            List list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                return false;
            }
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), strAXYSYCVY, true)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return false;
        }
    }
}
