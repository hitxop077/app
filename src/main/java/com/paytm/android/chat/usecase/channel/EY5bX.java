package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.bean.UserType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EY5bX {
    public static final String eszJ2B0a = Reflection.getOrCreateKotlinClass(ZKBAd.class).getSimpleName();

    public static final Y2.SFMiYa aXYSYCVY(TPlO3 tPlO3, boolean z10) {
        String strBsO5Vo;
        Intrinsics.checkNotNullParameter(tPlO3, "<this>");
        if (z10) {
            String strBsO5Vo2 = tPlO3.bsO5Vo();
            if (strBsO5Vo2 == null || StringsKt.isBlank(strBsO5Vo2)) {
                strBsO5Vo = null;
            } else {
                strBsO5Vo = "+91 " + tPlO3.bsO5Vo();
            }
        } else {
            strBsO5Vo = tPlO3.bsO5Vo();
        }
        String str = strBsO5Vo;
        String strRJCQt16 = tPlO3.rJCQt16();
        boolean zEgsKh = tPlO3.egsKh();
        String strOyaOvpOs = tPlO3.oyaOvpOs();
        String str2 = strOyaOvpOs == null ? "" : strOyaOvpOs;
        boolean z11 = Intrinsics.areEqual(tPlO3.f4bPf(), Boolean.TRUE) || tPlO3.mK94T() == RegistrationStatus.DELETED_ON_PAYTM;
        String strEImdmIyv = tPlO3.eImdmIyv();
        String str3 = strEImdmIyv == null ? "" : strEImdmIyv;
        UserType userTypeWtGiK9b = tPlO3.wtGiK9b();
        boolean zCeTXybVl = tPlO3.ceTXybVl();
        String strUYRSwDm = tPlO3.uYRSwDm();
        return new Y2.SFMiYa(strRJCQt16, z11, str2, str3, zEgsKh, str, userTypeWtGiK9b, zCeTXybVl, strUYRSwDm == null ? "" : strUYRSwDm, tPlO3.yxejkub(), tPlO3.jAM6dcNA());
    }
}
