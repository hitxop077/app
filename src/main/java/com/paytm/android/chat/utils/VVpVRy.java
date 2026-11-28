package com.paytm.android.chat.utils;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VVpVRy {
    public static final q2br1ibc.HicDZW aXYSYCVY(q2br1ibc.HicDZW materialShapeDrawable, Float f10, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(materialShapeDrawable, "materialShapeDrawable");
        materialShapeDrawable.pXVfQS(Paint.Style.FILL_AND_STROKE);
        materialShapeDrawable.e13FQ6(f10 != null ? f10.floatValue() : 0.0f);
        if (num != null) {
            materialShapeDrawable.qCP0O(ColorStateList.valueOf(num.intValue()));
        }
        if (num2 != null) {
            materialShapeDrawable.oqgjooY(ColorStateList.valueOf(num2.intValue()));
        }
        return materialShapeDrawable;
    }

    public static final q2br1ibc.HicDZW eLbhX59K(float f10, float f11, float f12, Integer num) {
        return aXYSYCVY(new q2br1ibc.HicDZW(q2br1ibc.SFMiYa.eszJ2B0a().jdF33N(new O0DWnU(f10, f11, f12)).yxejkub(O5Z56VT6.aXYSYCVY(8.0f)).uTIfLNK0()), null, null, num);
    }

    public static final q2br1ibc.HicDZW eszJ2B0a(int i10, Float f10) {
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(q2br1ibc.SFMiYa.eszJ2B0a().yxejkub(f10 != null ? f10.floatValue() : 0.0f).uTIfLNK0());
        hicDZW.oqgjooY(ColorStateList.valueOf(i10));
        return hicDZW;
    }
}
